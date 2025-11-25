package com.example.helenals.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.helenals.model.Novela;

import java.util.ArrayList;

public class NovelaDAO {

    private DBHelper helper;
    private SQLiteDatabase db;

    public NovelaDAO(Context ctx) {
        helper = new DBHelper(ctx);
        db = helper.getWritableDatabase();
    }

    // INSERT ------------------------------------------------------
    public long inserir(Novela novela) {
        ContentValues cv = new ContentValues();
        cv.put("nome", novela.getNome());
        cv.put("anoLancamento", novela.getAnoLancamento());
        cv.put("anoVista", novela.getAnoVista());
        cv.put("autor", novela.getAutor());
        cv.put("favorito", novela.getFavorito());   // <-- FALTAVA!
        cv.put("nota", novela.getNota());

        return db.insert("novela", null, cv);
    }

    // SELECT ------------------------------------------------------
    public ArrayList<Novela> listar() {
        ArrayList<Novela> lista = new ArrayList<>();

        Cursor c = db.rawQuery("SELECT * FROM novela ORDER BY id DESC", null);

        while (c.moveToNext()) {
            Novela n = new Novela();
            n.setId(c.getInt(c.getColumnIndexOrThrow("id")));
            n.setNome(c.getString(c.getColumnIndexOrThrow("nome")));
            n.setAnoLancamento(c.getInt(c.getColumnIndexOrThrow("anoLancamento")));
            n.setAnoVista(c.getInt(c.getColumnIndexOrThrow("anoVista")));
            n.setAutor(c.getString(c.getColumnIndexOrThrow("autor")));
            n.setFavorito(c.getString(c.getColumnIndexOrThrow("favorito")));
            n.setNota(c.getDouble(c.getColumnIndexOrThrow("nota")));

            lista.add(n);
        }

        c.close();
        return lista;
    }

    // DELETE ------------------------------------------------------
    public void excluir(int id) {
        db.delete("novela", "id=?", new String[]{String.valueOf(id)});
    }
}
