package com.portifolio.sistemamilhas;

public class Cliente {
    private String nome;
    private int saldoDeMilhas;

    // ESSE É O CARA QUE SALVA O DIA
    public Cliente() {
    }

    public Cliente(String nome, int saldoDeMilhas) {
        this.nome = nome;
        this.saldoDeMilhas = saldoDeMilhas;
    }

    public String getNome() {return nome;}
    public void setNome(String nome) { this.nome = nome; }

    public int getSaldoDeMilhas() {return saldoDeMilhas;}
    public void setSaldoDeMilhas(int saldoDeMilhas) { this.saldoDeMilhas = saldoDeMilhas; }
}