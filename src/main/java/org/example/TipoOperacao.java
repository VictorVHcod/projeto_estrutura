package org.example;

public enum TipoOperacao {
    INSERCAO("Inserção"),
    ADICAO("Adição"),
    REMOCAO("Remoção");

    private final String nomeExibicao;

    TipoOperacao(String nomeExibicao) {
        this.nomeExibicao = nomeExibicao;
    }

    //Retorna o nome da exibição

    public String getNomeExibicao() {
        return nomeExibicao;
    }

    @Override
    public String toString() {
        return nomeExibicao;
    }
}
