package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    private final Scanner scanner;
    private final EditorTexto editor;

    // Gerenciador de histórico
    private final Historico historico;

    // Flag para controlar o loop principal */
    private boolean rodando;

    //menu de dependências

    public Menu(EditorTexto editor, Historico historico) {
        this.scanner = new Scanner(System.in);
        this.editor = editor;
        this.historico = historico;
        this.rodando = true;
    }


    public void iniciar() {
        imprimirCabecalho();

        while (rodando) {
            imprimirMenu();
            int opcao = lerOpcaoInteira("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> inserirTexto();
                case 2 -> adicionarPalavras();
                case 3 -> removerPalavras();
                case 4 -> desfazerOperacao();
                case 5 -> consultarHistorico();
                case 6 -> visualizarTextoAtual();
                case 7 -> sair();
                default -> imprimirErro("Opção inválida! Digite um número entre 1 e 7.");
            }

            if (rodando) {
                pausar();
            }
        }

        scanner.close();
        imprimirRodape();
    }

    private void imprimirCabecalho() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE HISTÓRICO E DESFAZER OPERAÇÕES ║");
        System.out.println("║           Editor de Texto com Pilha            ║");
        System.out.println("║              Bryan & Victor                    ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
    }

    private void imprimirRodape() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║           Obrigado por usar o editor!          ║");
        System.out.println("║              Até a próxima!                    ║");
        System.out.println("╚═══════════════════════════════════════════════╝\n");
    }

    private void imprimirMenu() {
        System.out.println("\n┌──────────────────────────────────────────────┐");
        System.out.println("│                    MENU                      │");
        System.out.println("├──────────────────────────────────────────────┤");
        System.out.println("│  1. Inserir texto inicial                    │");
        System.out.println("│  2. Adicionar palavras                       │");
        System.out.println("│  3. Remover palavras                         │");
        System.out.println("│  4. Desfazer última operação (UNDO)          │");
        System.out.println("│  5. Consultar histórico                      │");
        System.out.println("│  6. Visualizar texto atual                   │");
        System.out.println("│  7. Sair                                     │");
        System.out.println("└──────────────────────────────────────────────┘");
    }

    private void inserirTexto() {
        System.out.print("\nDigite o texto inicial: ");
        String texto = scanner.nextLine();

        if (texto.trim().isEmpty()) {
            imprimirErro("Texto não pode ser vazio!");
            return;
        }

        Comando cmd = new ComandoInserirTexto(texto);
        historico.executarERegistrar(cmd, editor);
        imprimirSucesso("Texto inserido com sucesso!");
        visualizarTextoAtual();
    }

    private void adicionarPalavras() {
        if (editor.estaVazio()) {
            imprimirErro("Nenhum texto inserido ainda! Use a opção 1 primeiro.");
            return;
        }

        System.out.print("\nDigite as palavras a adicionar: ");
        String palavras = scanner.nextLine();

        if (palavras.trim().isEmpty()) {
            imprimirErro("Palavras não podem ser vazias!");
            return;
        }

        Comando cmd = new ComandoAdicionarPalavras(palavras);
        historico.executarERegistrar(cmd, editor);
        imprimirSucesso("Palavras adicionadas com sucesso!");
        visualizarTextoAtual();
    }

    private void removerPalavras() {
        if (editor.estaVazio()) {
            imprimirErro("Nenhum texto inserido ainda! Use a opção 1 primeiro.");
            return;
        }

        int qtdPalavras = editor.getQuantidadePalavras();
        System.out.printf("\nTexto atual tem %d palavra(s).\n", qtdPalavras);
        System.out.println("Índices válidos: 0 a " + (qtdPalavras - 1));

        int indiceInicial = lerOpcaoInteira("Índice da primeira palavra a remover: ");
        if (indiceInicial < 0 || indiceInicial >= qtdPalavras) {
            imprimirErro("Índice inválido! Deve estar entre 0 e " + (qtdPalavras - 1));
            return;
        }

        int maxQtd = qtdPalavras - indiceInicial;
        int quantidade = lerOpcaoInteira("Quantidade de palavras a remover (máx " + maxQtd + "): ");
        if (quantidade <= 0 || quantidade > maxQtd) {
            imprimirErro("Quantidade inválida! Deve estar entre 1 e " + maxQtd);
            return;
        }

        Comando cmd = new ComandoRemoverPalavras(indiceInicial, quantidade);
        historico.executarERegistrar(cmd, editor);
        imprimirSucesso("Palavras removidas com sucesso!");
        visualizarTextoAtual();
    }

    private void desfazerOperacao() {
        if (!historico.podeDesfazer()) {
            imprimirAviso("Nenhuma operação para desfazer! Histórico vazio.");
            return;
        }

        Comando ultimoCmd = historico.getUltimoComando();
        System.out.printf("\nÚltima operação: %s\n", ultimoCmd.getDescricao());
        System.out.print("Confirmar desfazer? (s/N): ");
        String confirmar = scanner.nextLine().trim().toLowerCase();

        if (confirmar.equals("s") || confirmar.equals("sim")) {
            boolean desfeito = historico.desfazer(editor);
            if (desfeito) {
                imprimirSucesso("Operação desfeita com sucesso!");
            } else {
                imprimirErro("Falha ao desfazer operação.");
            }
            visualizarTextoAtual();
        } else {
            imprimirInfo("Desfazer cancelado.");
        }
    }

    private void consultarHistorico() {
        System.out.println(historico.getHistoricoFormatado());
    }

    private void visualizarTextoAtual() {
        System.out.println(editor.getStatus());
    }

    private void sair() {
        rodando = false;
    }

    /** Pausa a execução até o usuário pressionar Enter. */
    private void pausar() {
        System.out.print("\nPressione Enter para continuar...");
        scanner.nextLine();
    }

    //Lê uma opção inteira do usuário com validação.

    private int lerOpcaoInteira(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                imprimirErro("Entrada inválida! Digite um número inteiro.");
            }
        }
    }

    // Exibe mensagem de sucesso
    private void imprimirSucesso(String msg) {
        System.out.println("\n✓ " + msg);
    }

    // Exibe mensagem de erro
    private void imprimirErro(String msg) {
        System.out.println("\n✗ ERRO: " + msg);
    }

    // Exibe mensagem de aviso
    private void imprimirAviso(String msg) {
        System.out.println("\n⚠ " + msg);
    }

    // Exibe mensagem informativa
    private void imprimirInfo(String msg) {
        System.out.println("\nℹ " + msg);
    }
}
