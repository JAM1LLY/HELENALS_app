package com.example.helenals;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.helenals.adapter.NovelaAdapter;
import com.example.helenals.db.NovelaDAO;
import com.example.helenals.model.Novela;

import java.util.ArrayList;

public class ListaNovelasActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private NovelaAdapter adapter;
    private ArrayList<Novela> novelas;
    private NovelaDAO dao;
    private Button bottomButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        recyclerView = findViewById(R.id.recyclerNovelas);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        bottomButton = findViewById(R.id.bottomButton);
        bottomButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Abre a Activity de adicionar novela
                Intent intent = new Intent(ListaNovelasActivity.this, AddNovelaActivity.class);
                startActivity(intent);
            }
        });

        dao = new NovelaDAO(this);
        novelas = dao.listar();

        adapter = new NovelaAdapter(this, novelas);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        atualizarLista(); // garante atualização ao voltar da tela de adicionar
    }

    private void atualizarLista() {
        novelas.clear();
        novelas.addAll(dao.listar());
        adapter.notifyDataSetChanged();
    }
}
