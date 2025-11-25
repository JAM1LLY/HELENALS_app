package com.example.helenals;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.helenals.db.NovelaDAO;
import com.example.helenals.model.Novela;

public class AddNovelaActivity extends AppCompatActivity {

    EditText nome, anoLanc, anoVista, autor, personagem, nota;
    Button salvar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_novela);

        nome = findViewById(R.id.editNome);
        anoLanc = findViewById(R.id.editAnoLancamento);
        anoVista = findViewById(R.id.editAnoVista);
        autor = findViewById(R.id.editAutor);
        personagem = findViewById(R.id.editPersonagem);
        nota = findViewById(R.id.editNota);
        salvar = findViewById(R.id.btnSalvar);

        salvar.setOnClickListener(v -> salvarNovela());
    }

    private void salvarNovela() {

        // --- Validação simples, porém completa ---
        if (nome.getText().toString().trim().isEmpty() ||
                anoLanc.getText().toString().trim().isEmpty() ||
                anoVista.getText().toString().trim().isEmpty() ||
                autor.getText().toString().trim().isEmpty() ||
                personagem.getText().toString().trim().isEmpty() ||
                nota.getText().toString().trim().isEmpty()) {

            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            Novela n = new Novela();
            n.setNome(nome.getText().toString().trim());
            n.setAnoLancamento(Integer.parseInt(anoLanc.getText().toString().trim()));
            n.setAnoVista(Integer.parseInt(anoVista.getText().toString().trim()));
            n.setAutor(autor.getText().toString().trim());
            n.setFavorito(personagem.getText().toString().trim());
            n.setNota(Double.parseDouble(nota.getText().toString().trim()));

            NovelaDAO dao = new NovelaDAO(this);
            long id = dao.inserir(n);

            if (id > 0) {
                Toast.makeText(this, "Novela adicionada!", Toast.LENGTH_SHORT).show();
                finish(); // volta pra main
            } else {
                Toast.makeText(this, "Erro ao salvar!", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            Toast.makeText(this, "Valores inválidos!", Toast.LENGTH_SHORT).show();
        }
    }
}
