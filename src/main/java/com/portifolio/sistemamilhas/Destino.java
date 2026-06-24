package com.portifolio.sistemamilhas;
public class Destino {

    private String nome;
    private String companhiaAerea;
    private int valorEmMilhas;

    public Destino(String pNome, String pCompanhia, int pValor) {
        nome = pNome;
        companhiaAerea = pCompanhia;
        valorEmMilhas = pValor;
    }

    public String getNome() { // A palavra 'return' cospe a informação para fora
        return nome;
    }

    public String getCompanhiaAerea() {
        return companhiaAerea;
    }

    // O 'int' avisa: "Eu vou cuspir um número inteiro de volta!"
    public int getValorEmMilhas() { // O 'int' avisa: "Eu vou cuspir um número inteiro de volta!"
        return valorEmMilhas;
    }

    public void setValorEmMilhas(int novoValor) {
        if (novoValor >= 0) {
            valorEmMilhas = novoValor;
        }
    }

}