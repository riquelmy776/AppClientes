package br.senai.appclientes;

public class Cliente {
    private final int id;
    private final String nome;
    private final String telefone;

    public Cliente(int id, String nome, String tel) {
        this.id = id;
        this.nome = nome;
        this.telefone = tel;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
}