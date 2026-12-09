package org.example;

public class Pilha<T> {

    //Array interno para armazenar os elementos */
    private Object[] elementos;

    //Índice do topo da pilha (-1 indica pilha vazia)
    private int topo;

    //Capacidade inicial padrão da pilha
    private static final int CAPACIDADE_PADRAO = 10;

    //Constrói uma pilha vazia com capacidade inicial padrão.

    public Pilha() {
        this(CAPACIDADE_PADRAO);
    }

    //Constrói uma pilha vazia com a capacidade inicial especificada.

    public Pilha(int capacidadeInicial) {
        if (capacidadeInicial <= 0) {
            throw new IllegalArgumentException("Capacidade inicial deve ser maior que zero");
        }
        this.elementos = new Object[capacidadeInicial];
        this.topo = -1;
    }

    /*
     * Insere um elemento no topo da pilha
     * Se a pilha estiver cheia, o array interno é redimensionado automaticamente
     * para o dobro da capacidade atual.
     */
    public T empilhar(T item) {
        if (item == null) {
            throw new NullPointerException("Não é permitido inserir elementos null na pilha");
        }

        garantirCapacidade(topo + 2);
        elementos[++topo] = item;
        return item;
    }

    //Remove e retorna o elemento do topo da pilha (pop).

    public T desempilhar() {
        if (estaVazia()) {
            throw new IllegalStateException("Não é possível remover de uma pilha vazia (underflow)");
        }
        T item = (T) elementos[topo];
        elementos[topo--] = null; // Ajuda o garbage collector
        return item;
    }

    //Retorna o elemento do topo da pilha sem removê-lo (peek).

    @SuppressWarnings("unchecked")
    public T topo() {
        if (estaVazia()) {
            throw new IllegalStateException("Não é possível consultar o topo de uma pilha vazia");
        }
        return (T) elementos[topo];
    }

    //Verifica se a pilha está vazia.

    public boolean estaVazia() {
        return topo == -1;
    }

    //Retorna o número de elementos na pilha.

    public int tamanho() {
        return topo + 1;
    }

    //Remove todos os elementos da pilha.

    public void limpar() {
        for (int i = 0; i <= topo; i++) {
            elementos[i] = null;
        }
        topo = -1;
    }

     //Garante que o array interno tenha capacidade suficiente.
     //Redimensiona para o dobro do tamanho atual se necessário.

    private void garantirCapacidade(int capacidadeMinima) {
        if (capacidadeMinima > elementos.length) {
            int novaCapacidade = elementos.length * 2;
            if (novaCapacidade < capacidadeMinima) {
                novaCapacidade = capacidadeMinima;
            }
            Object[] novosElementos = new Object[novaCapacidade];
            System.arraycopy(elementos, 0, novosElementos, 0, elementos.length);
            elementos = novosElementos;
        }
    }

    //Retorna uma representação em string da pilha (do topo para a base).

    @Override
    public String toString() {
        if (estaVazia()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = topo; i >= 0; i--) {
            sb.append(elementos[i]);
            if (i > 0) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
