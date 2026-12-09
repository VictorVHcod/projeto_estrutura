package org.example;

public class Historico {

    private final Pilha<Comando> pilhaComandos;

    private final int tamanhoMaximo;

     //Constrói um histórico com tamanho ilimitado

    public Historico() {
        this(0);
    }

    //Constrói um histórico com tamanho máximo opcional.

    public Historico(int tamanhoMaximo) {
        this.pilhaComandos = new Pilha<>();
        this.tamanhoMaximo = tamanhoMaximo;
    }

    //Executa um comando e o registra no histórico

    public void executarERegistrar(Comando comando, EditorTexto editor) {
        if (comando == null) {
            throw new IllegalArgumentException("Comando não pode ser null");
        }
        if (editor == null) {
            throw new IllegalArgumentException("Editor não pode ser null");
        }

        // Executa o comando
        comando.executar(editor);

        // Gerencia tamanho máximo se definido
        if (tamanhoMaximo > 0 && pilhaComandos.tamanho() >= tamanhoMaximo) {
            // Remove o mais antigo (base da pilha) - requer reconstrução
            removerMaisAntigo();
        }

        // Empilha o comando executado
        pilhaComandos.empilhar(comando);
    }

    private void removerMaisAntigo() {
        if (pilhaComandos.estaVazia()) {
            return;
        }

        // Desempilha para um arrey temporário
        Comando[] temp = new Comando[pilhaComandos.tamanho()];
        for (int i = temp.length - 1; i >= 0; i--) {
            temp[i] = pilhaComandos.desempilhar();
        }

        // Reempilha pulando o primeiro
        for (int i = 1; i < temp.length; i++) {
            pilhaComandos.empilhar(temp[i]);
        }
    }

    public boolean desfazer(EditorTexto editor) {
        if (editor == null) {
            throw new IllegalArgumentException("Editor não pode ser null");
        }

        if (pilhaComandos.estaVazia()) {
            return false;
        }

        Comando ultimoComando = pilhaComandos.desempilhar();
        ultimoComando.desfazer(editor);
        return true;
    }

    // Verifica se há operações para desfazer

    public boolean podeDesfazer() {
        return !pilhaComandos.estaVazia();
    }

    // Retorna o número de operações no histórico.

    public int tamanho() {
        return pilhaComandos.tamanho();
    }

    // Verifica se o histórico está vazio

    public boolean estaVazio() {
        return pilhaComandos.estaVazia();
    }

    // Limpa todo o histórico de operações

    public void limpar() {
        pilhaComandos.limpar();
    }

    public String getHistoricoFormatado() {
        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════\n");
        sb.append("         HISTÓRICO DE OPERAÇÕES\n");
        sb.append("═══════════════════════════════════════\n");

        if (pilhaComandos.estaVazia()) {
            sb.append("(Nenhuma operação registrada)\n");
        } else {
            // Para mostrar do topo para a base, precisamos acessar os elementos
            // Criamos uma cópia para iterar sem modificar a original
            Pilha<Comando> pilhaTemp = new Pilha<>();
            Comando[] comandos = new Comando[pilhaComandos.tamanho()];

            // Desempilha para array (topo primeiro)
            for (int i = 0; i < comandos.length; i++) {
                comandos[i] = pilhaComandos.desempilhar();
            }

            // Exibe e reempilha
            for (int i = 0; i < comandos.length; i++) {
                Comando cmd = comandos[i];
                sb.append(String.format("  %d. %s\n", i + 1, cmd.getDescricao()));
                pilhaTemp.empilhar(cmd);
            }

            // Restaura a pilha original
            while (!pilhaTemp.estaVazia()) {
                pilhaComandos.empilhar(pilhaTemp.desempilhar());
            }
        }

        sb.append("═══════════════════════════════════════\n");
        sb.append(String.format("Total: %d operação(ões) | LIFO: última executada = primeira a desfazer\n", tamanho()));
        return sb.toString();
    }

    //Retorna o comando mais recente (topo da pilha) sem removê-lo.

    public Comando getUltimoComando() {
        if (pilhaComandos.estaVazia()) {
            return null;
        }
        return pilhaComandos.topo();
    }

    //Retorna o tamanho máximo configurado para o histórico.

    public int getTamanhoMaximo() {
        return tamanhoMaximo;
    }
}
