public class Pilha {
    private No topo;
    private int tamanho;

    private class No {
        RegistroAtendimento valor;
        No proximo;

        No(RegistroAtendimento valor) {
            this.valor = valor;
        }
    }

    public void empilhar(RegistroAtendimento cliente) {
        No novo = new No(cliente);
        novo.proximo = topo;
        topo = novo;
        tamanho++;
    }

    public RegistroAtendimento desempilhar() {
        if (topo == null) {
            return null;
        }

        RegistroAtendimento cliente = topo.valor;
        topo = topo.proximo;
        tamanho--;
        return cliente;
    }

    public boolean vazia() {
        return topo == null;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void mostrar() {
        if (vazia()) {
            System.out.println("Nenhum atendimento nesse guiche.");
            return;
        }

        No aux = topo;
        while (aux != null) {
            aux.valor.mostrar();
            aux = aux.proximo;
        }
    }
}
