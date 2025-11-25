package com.example.helenals;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.helenals.adapter.NovelaAdapter;
import com.example.helenals.db.NovelaDAO;
import com.example.helenals.model.Novela;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recycler;
    NovelaAdapter adapter;
    NovelaDAO dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dao = new NovelaDAO(this);

        recycler = findViewById(R.id.recyclerNovelas);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        findViewById(R.id.bottomButton).setOnClickListener(v ->
                startActivity(new Intent(this, AddNovelaActivity.class))
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        ArrayList<Novela> lista = dao.listar();
        adapter = new NovelaAdapter(this, lista);
        recycler.setAdapter(adapter);
    }
}
