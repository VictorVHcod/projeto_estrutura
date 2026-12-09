package org.example;

public class Principal {

    //Ponto de entrada da aplicação.

    public static void main(String[] args) {
        try {
            System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        } catch (Exception ignored) {
        }

        EditorTexto editor = new EditorTexto();
        Historico historico = new Historico();
        Menu menu = new Menu(editor, historico);

        menu.iniciar();
    }
}
