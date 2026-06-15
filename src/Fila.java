public class Fila {
    private No inicio;
    private No fim;
    private int tamanho;

    private class No {
        RegistroAtendimento valor;
        No proximo;

        No(RegistroAtendimento valor) {
            this.valor = valor;
        }
    }

    public void inserir(RegistroAtendimento cliente) {
        No novo = new No(cliente);

        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }

        tamanho++;
    }

    public RegistroAtendimento remover() {
        if (inicio == null) {
            return null;
        }

        RegistroAtendimento cliente = inicio.valor;
        inicio = inicio.proximo;

        if (inicio == null) {
            fim = null;
        }

        tamanho--;
        return cliente;
    }

    public boolean vazia() {
        return inicio == null;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void mostrar(String nome) {
        System.out.println("\n" + nome);

        if (vazia()) {
            System.out.println("Fila vazia.");
            return;
        }

        No aux = inicio;
        while (aux != null) {
            System.out.println("Cliente " + aux.valor.getId() + " - " + aux.valor.getTipo() +
                    " - entrada: " + aux.valor.getHoraEntrada());
            aux = aux.proximo;
        }
    }
}
