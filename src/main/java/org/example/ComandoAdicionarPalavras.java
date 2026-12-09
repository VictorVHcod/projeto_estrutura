package org.example;

public class ComandoAdicionarPalavras implements Comando {

    private final String palavras;

    private String textoAnterior;

     // Cria um comando de adição de palavras

    public ComandoAdicionarPalavras(String palavras) {
        if (palavras == null || palavras.trim().isEmpty()) {
            throw new IllegalArgumentException("Palavras a serem adicionadas não podem ser null ou vazias");
        }
        this.palavras = palavras.trim();
        this.textoAnterior = "";
    }

    @Override
    public void executar(EditorTexto editor) {
        // Salva o estado atual antes de modificar
        this.textoAnterior = editor.getTexto();

        String textoAtual = editor.getTexto();
        String novoTexto;

        if (textoAtual.isEmpty()) {
            novoTexto = palavras;
        } else {
            // Adiciona espaço se o texto atual não terminar com espaço
            // e as palavras não começarem com espaço
            if (!textoAtual.endsWith(" ") && !palavras.startsWith(" ")) {
                novoTexto = textoAtual + " " + palavras;
            } else {
                novoTexto = textoAtual + palavras;
            }
        }

        editor.setTexto(novoTexto);
    }

    @Override
    public void desfazer(EditorTexto editor) {
        // Restaura o texto anterior
        editor.setTexto(textoAnterior);
    }

    @Override
    public String getDescricao() {
        String preview = palavras.length() > 30 ? palavras.substring(0, 30) + "..." : palavras;
        return String.format("[%s] Adicionou palavras: \"%s\"", TipoOperacao.ADICAO, preview);
    }

    @Override
    public TipoOperacao getTipo() {
        return TipoOperacao.ADICAO;
    }

    //Retorna as palavras que foram adicionadas.

    public String getPalavras() {
        return palavras;
    }

    //Retorna o texto anterior (estado antes da adição).

    public String getTextoAnterior() {
        return textoAnterior;
    }
}
