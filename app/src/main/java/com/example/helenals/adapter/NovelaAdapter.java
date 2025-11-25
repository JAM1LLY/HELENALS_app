package com.example.helenals.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.helenals.R;
import com.example.helenals.db.NovelaDAO;
import com.example.helenals.model.Novela;

import java.util.ArrayList;

public class NovelaAdapter extends RecyclerView.Adapter<NovelaAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Novela> lista;
    private NovelaDAO dao;

    public NovelaAdapter(Context context, ArrayList<Novela> lista) {
        this.context = context;
        this.lista = lista;
        this.dao = new NovelaDAO(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_novela, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Novela n = lista.get(position);

        holder.nome.setText(n.getNome());
        holder.info.setText("Lançada: " + n.getAnoLancamento() + " | Vista: " + n.getAnoVista());
        holder.favorito.setText("Favorito: " + n.getFavorito());
        holder.nota.setText("Nota: " + n.getNota());

        // AÇÃO DO BOTÃO EXCLUIR
        holder.btnDelete.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            Novela novela = lista.get(pos);

            // EXCLUI DO BANCO
            dao.excluir(novela.getId());

            // REMOVE DA LISTA
            lista.remove(pos);

            // ATUALIZA A TELA
            notifyItemRemoved(pos);

            Toast.makeText(context, "Novela excluída!", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nome, info, favorito, nota;
        ImageView btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            nome = itemView.findViewById(R.id.txtNome);
            info = itemView.findViewById(R.id.txtInfo);
            favorito = itemView.findViewById(R.id.txtFavorito);
            nota = itemView.findViewById(R.id.txtNota);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
