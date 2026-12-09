package org.example;

public class EditorTexto {

    private String texto;


    // Constrói um editor vazio.

    public EditorTexto() {
        this.texto = "";
    }

    //Constrói um editor com texto inicial.

    public EditorTexto(String textoInicial) {
        this.texto = textoInicial != null ? textoInicial : "";
    }

    //Retorna o texto atual do editor.

    public String getTexto() {
        return texto;
    }

    // Define o texto do editor diretamente (usado por comandos e undo).

    public void setTexto(String texto) {
        this.texto = texto != null ? texto : "";
    }

    // Verifica se o editor está vazio.

    public boolean estaVazio() {
        return texto == null || texto.trim().isEmpty();
    }


     // Retorna o número de palavras no texto atual.
     // Palavras são separadas por espaços em branco.

    public int getQuantidadePalavras() {
        if (estaVazio()) {
            return 0;
        }
        return texto.trim().split("\\s+").length;
    }

     //Retorna a palavra em um índice específico (base 0).

    public String getPalavraEm(int indice) {
        if (estaVazio() || indice < 0) {
            return "";
        }
        String[] palavras = texto.trim().split("\\s+");
        if (indice >= palavras.length) {
            return "";
        }
        return palavras[indice];
    }


     //Retorna uma representação formatada do estado do editor.

    public String getStatus() {
        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════\n");
        sb.append("           EDITOR DE TEXTO\n");
        sb.append("═══════════════════════════════════════\n");
        sb.append(String.format("Texto atual: \"%s\"\n", texto.isEmpty() ? "(vazio)" : texto));
        sb.append(String.format("Palavras: %d | Caracteres: %d\n", getQuantidadePalavras(), texto.length()));
        sb.append("═══════════════════════════════════════");
        return sb.toString();
    }

     //Limpa o texto do editor

    public void limpar() {
        this.texto = "";
    }

    @Override
    public String toString() {
        return texto;
    }
}
