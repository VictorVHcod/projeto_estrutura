package org.example;

public class ComandoInserirTexto implements Comando {

    private final String texto;
    private String textoAnterior;

    //Cria um comando de inserção de texto.

    public ComandoInserirTexto(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("Texto a ser inserido não pode ser null");
        }
        this.texto = texto;
        this.textoAnterior = "";
    }

    @Override
    public void executar(EditorTexto editor) {
        // Salva o estado atual antes de modificar
        this.textoAnterior = editor.getTexto();
        // Define o novo texto
        editor.setTexto(texto);
    }

    @Override
    public void desfazer(EditorTexto editor) {
        // Restaura o texto anterior
        editor.setTexto(textoAnterior);
    }

    @Override
    public String getDescricao() {
        String preview = texto.length() > 30 ? texto.substring(0, 30) + "..." : texto;
        return String.format("[%s] Inseriu texto inicial: \"%s\"", TipoOperacao.INSERCAO, preview);
    }

    @Override
    public TipoOperacao getTipo() {
        return TipoOperacao.INSERCAO;
    }

    //Retorna o texto que foi inserido.

    public String getTexto() {
        return texto;
    }

    //Retorna o texto anterior (estado antes da inserção).

    public String getTextoAnterior() {
        return textoAnterior;
    }
}
