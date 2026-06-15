public class Testes {
    public static void main(String[] args) {
        System.out.println("Testando fila:");
        testarFila();

        System.out.println("\nTestando pilha:");
        testarPilha();

        System.out.println("\nTestando quicksort:");
        testarQuickSort();

        System.out.println("\nTestando um fluxo simples do banco:");
        testarBanco();
    }

    private static void testarFila() {
        Fila fila = new Fila();

        fila.inserir(new RegistroAtendimento(1, false, 0, 5));
        fila.inserir(new RegistroAtendimento(2, false, 1, 5));
        fila.inserir(new RegistroAtendimento(3, false, 2, 5));

        System.out.println("Saiu cliente: " + fila.remover().getId());
        System.out.println("Saiu cliente: " + fila.remover().getId());
        System.out.println("Saiu cliente: " + fila.remover().getId());
        System.out.println("Fila vazia? " + fila.vazia());
    }

    private static void testarPilha() {
        Pilha pilha = new Pilha();

        pilha.empilhar(new RegistroAtendimento(1, false, 0, 5));
        pilha.empilhar(new RegistroAtendimento(2, false, 1, 5));
        pilha.empilhar(new RegistroAtendimento(3, false, 2, 5));

        System.out.println("Saiu cliente: " + pilha.desempilhar().getId());
        System.out.println("Saiu cliente: " + pilha.desempilhar().getId());
        System.out.println("Saiu cliente: " + pilha.desempilhar().getId());
        System.out.println("Pilha vazia? " + pilha.vazia());
    }

    private static void testarQuickSort() {
        RegistroAtendimento[] v = new RegistroAtendimento[4];

        v[0] = new RegistroAtendimento(1, false, 0, 5);
        v[0].iniciarAtendimento(12, "Geral 1");

        v[1] = new RegistroAtendimento(2, true, 0, 5);
        v[1].iniciarAtendimento(3, "Preferencial");

        v[2] = new RegistroAtendimento(3, false, 0, 5);
        v[2].iniciarAtendimento(9, "Geral 2");

        v[3] = new RegistroAtendimento(4, true, 0, 5);
        v[3].iniciarAtendimento(1, "Preferencial");

        QuickSort.ordenar(v, 4, QuickSort.POR_ESPERA);

        for (int i = 0; i < v.length; i++) {
            System.out.println("Cliente " + v[i].getId() + " - espera: " + v[i].getTempoEspera());
        }
    }

    private static void testarBanco() {
        BancoAtendimento banco = new BancoAtendimento();

        banco.adicionarCliente(true, 0, 10);
        banco.adicionarCliente(false, 1, 8);
        banco.adicionarCliente(true, 2, 5);
        banco.adicionarCliente(false, 3, 12);

        banco.chamarProximo();
        banco.chamarProximo();
        banco.chamarProximo();
        banco.chamarProximo();

        banco.relatorio();
    }
}
