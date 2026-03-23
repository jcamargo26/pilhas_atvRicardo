package Pilha;

public class PilhaDinamica {

    private No topo;

    public PilhaDinamica() {
        this.topo = null;   //inicializando pilha vazia (sem elementos)
    }

    public boolean estaVazia() {
        return topo == null;    //se o topo for null, não existe nenhum elemento na pilha
    }

    public void empilhar(int elemento) {
        No novo = new No(elemento);   //cria um novo nó com o valor recebido
        novo.proximo = topo;          //o novo nó aponta para o antigo topo
        topo = novo;                 //atualiza o topo para o novo nó (LIFO)
    }

    public int desempilhar() {
        if (estaVazia()) {
            System.out.println("Pilha vazia.");
            return -1;
        }

        int valor = topo.conteudo;   //guarda o valor do topo atual
        topo = topo.proximo;         //move o topo para o próximo elemento (remove o atual)
        return valor;                //retorna o valor removido
    }

    public int topo() {
        if (estaVazia()) {
            System.out.println("Pilha vazia.");
            return -1;
        }
        return topo.conteudo;    //retorna o valor do topo sem remover
    }

    public void exibir() {
        if (estaVazia()) {
            System.out.println("Pilha vazia.");
            return;
        }

        No atual = topo;    //começa pelo topo
        while (atual != null) {
            System.out.println(atual.conteudo);   //mostra cada elemento da pilha
            atual = atual.proximo;               //vai para o próximo nó
        }
    }
}