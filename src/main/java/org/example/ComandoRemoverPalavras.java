package org.example;

public class ComandoRemoverPalavras implements Comando {

    /** Índice da primeira palavra a remover (base 0) */
    private final int indiceInicial;

    /** Quantidade de palavras a remover */
    private final int quantidade;

    /** Estado anterior do texto (para undo) */
    private String textoAnterior;

    /** Palavras que foram removidas (para informação no histórico) */
    private String palavrasRemovidas;

    /**
     * Cria um comando de remoção de palavras.
     *
     * @param indiceInicial índice da primeira palavra a remover (base 0)
     * @param quantidade    quantidade de palavras a remover (deve ser > 0)
     * @throws IllegalArgumentException se indiceInicial for negativo ou quantidade <= 0
     */
    public ComandoRemoverPalavras(int indiceInicial, int quantidade) {
        if (indiceInicial < 0) {
            throw new IllegalArgumentException("Índice inicial não pode ser negativo");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade de palavras a remover deve ser maior que zero");
        }
        this.indiceInicial = indiceInicial;
        this.quantidade = quantidade;
        this.textoAnterior = "";
        this.palavrasRemovidas = "";
    }

    @Override
    public void executar(EditorTexto editor) {
        // Salva o estado atual antes de modificar
        this.textoAnterior = editor.getTexto();

        String textoAtual = editor.getTexto();
        if (textoAtual.isEmpty()) {
            this.palavrasRemovidas = "";
            return; // Nada a remover
        }

        // Divide o texto em palavras (separadas por espaços)
        String[] palavras = textoAtual.split("\\s+");

        // Verifica se o índice é válido
        if (indiceInicial >= palavras.length) {
            this.palavrasRemovidas = "";
            return;
        }

        // Calcula o fim da remoção (não ultrapassa o array)
        int indiceFinal = Math.min(indiceInicial + quantidade, palavras.length);

        // Captura as palavras que serão removidas
        StringBuilder removidas = new StringBuilder();
        for (int i = indiceInicial; i < indiceFinal; i++) {
            if (i > indiceInicial) {
                removidas.append(" ");
            }
            removidas.append(palavras[i]);
        }
        this.palavrasRemovidas = removidas.toString();

        // Reconstrói o texto sem as palavras removidas
        StringBuilder novoTexto = new StringBuilder();
        for (int i = 0; i < palavras.length; i++) {
            if (i < indiceInicial || i >= indiceFinal) {
                if (novoTexto.length() > 0) {
                    novoTexto.append(" ");
                }
                novoTexto.append(palavras[i]);
            }
        }

        editor.setTexto(novoTexto.toString());
    }

    @Override
    public void desfazer(EditorTexto editor) {
        // Restaura o texto anterior completo
        editor.setTexto(textoAnterior);
    }

    @Override
    public String getDescricao() {
        if (palavrasRemovidas.isEmpty()) {
            return String.format("[%s] Tentou remover %d palavra(s) a partir do índice %d (sem efeito - texto vazio ou índice inválido)",
                    TipoOperacao.REMOCAO, quantidade, indiceInicial);
        }
        String preview = palavrasRemovidas.length() > 30 ? palavrasRemovidas.substring(0, 30) + "..." : palavrasRemovidas;
        return String.format("[%s] Removeu %d palavra(s) a partir do índice %d: \"%s\"",
                TipoOperacao.REMOCAO, quantidade, indiceInicial, preview);
    }

    @Override
    public TipoOperacao getTipo() {
        return TipoOperacao.REMOCAO;
    }

    //Retorna o índice inicial da remoção.

    public int getIndiceInicial() {
        return indiceInicial;
    }

    //Retorna a quantidade de palavras removidas.

    public int getQuantidade() {
        return quantidade;
    }

    //Retorna as palavras que foram efetivamente removidas.

    public String getPalavrasRemovidas() {
        return palavrasRemovidas;
    }

    //Retorna o texto anterior (estado antes da remoção).

    public String getTextoAnterior() {
        return textoAnterior;
    }
}