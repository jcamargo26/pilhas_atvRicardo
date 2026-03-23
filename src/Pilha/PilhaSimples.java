package Pilha;

public class PilhaSimples {
    int[] pilha;
    int topo;

    public PilhaSimples(int tamanho) {
        pilha = new int[tamanho];   //inicializando pilha
        topo = -1;
    }

    public void empilhar(int elemento) {
        if (!estaCheio()) {
            topo++;     //adiciona indice no topo para ser o LIFO
            pilha[topo] = elemento;
        }

    }

    public int desempilhar() {
        if (!estaVazio()) {
            int valor = pilha[topo];
            topo--;        //tira o elemento da pilha, e diminui um indice para trocar o elemento que é o topo
            return valor;
        }
        return -1;
    }

    public boolean estaCheio() {
        return topo == pilha.length - 1;    //se o topo for igual o tamanho da pilha, ele implementou topo++ ate chegar o fim
    }

    public boolean estaVazio() {
        return topo == -1;      //se o topo for -1, quer dizer que ele está na posicao inicial e nao incrementou, não existe elemento
    }

    public void exibir() {
        if (estaVazio()) {
            System.out.println("Pilha vazia!");
            return;
        }
        for (int i = topo; i >= 0; i--) {
            System.out.println(pilha[i]);
        }
    }
}

