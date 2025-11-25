package com.example.helenals.model;

public class Novela {
    private int id;
    private String nome;
    private int anoLancamento;
    private int anoVista;
    private String autor;        // <-- ADICIONADO
    private String favorito;
    private double nota;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getAnoLancamento() { return anoLancamento; }
    public void setAnoLancamento(int anoLancamento) { this.anoLancamento = anoLancamento; }

    public int getAnoVista() { return anoVista; }
    public void setAnoVista(int anoVista) { this.anoVista = anoVista; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getFavorito() { return favorito; }
    public void setFavorito(String favorito) { this.favorito = favorito; }

    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }
}
