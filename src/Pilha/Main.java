package Pilha;

public class Main {
    public static void main(String[] args) {


        // PILHA SIMPLES (ARRAY)
        PilhaSimples p = new PilhaSimples(5);
        int removido;

        System.out.println("===PILHA SIMPLES===");

        System.out.println("Empilhando: ");
        p.empilhar(10);
        p.empilhar(20);
        p.empilhar(30);

        p.exibir();

        System.out.println("\nDesempilhando: ");
        removido = p.desempilhar();
        System.out.println("Removido: " + removido);

        p.exibir();

        System.out.println("\nEmpilhando mais: ");
        p.empilhar(40);
        p.empilhar(50);
        p.empilhar(60);

        p.exibir();

        System.out.println("\nEsvaziando:");
        while (!p.estaVazio()) {
            System.out.println("Removido: " + p.desempilhar());
        }

        p.exibir();

        // =========================
        // PILHA DINÂMICA
        // =========================
        PilhaDinamica pd = new PilhaDinamica();
        int removidoD;

        System.out.println("\n\n===PILHA DINÂMICA===");

        System.out.println("Empilhando: ");
        pd.empilhar(10);
        pd.empilhar(20);
        pd.empilhar(30);

        pd.exibir();

        System.out.println("\nDesempilhando: ");
        removidoD = pd.desempilhar();
        System.out.println("Removido: " + removidoD);

        pd.exibir();

        System.out.println("\nEmpilhando mais: ");
        pd.empilhar(40);
        pd.empilhar(50);

        pd.exibir();

        System.out.println("\nEsvaziando:");
        while (!pd.estaVazia()) {
            System.out.println("Removido: " + pd.desempilhar());
        }

        pd.exibir();

    }

}