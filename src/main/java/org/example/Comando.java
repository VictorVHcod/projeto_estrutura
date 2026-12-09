package org.example;

public interface Comando {

    void executar(EditorTexto editor);

    void desfazer(EditorTexto editor);

    String getDescricao();

    TipoOperacao getTipo();
}
