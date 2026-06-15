public class Guiche {
    private String nome;
    private TipoGuiche tipo;
    private Pilha historico;
    private int livreEm;
    private int qtdNormal;
    private int qtdPrioridade;
    private boolean ultimoFoiPrioridade;

    public Guiche(String nome, TipoGuiche tipo) {
        this.nome = nome;
        this.tipo = tipo;
        this.historico = new Pilha();
        this.livreEm = 0;
    }

    public void atender(RegistroAtendimento cliente, int horaInicio) {
        cliente.iniciarAtendimento(horaInicio, nome);
        historico.empilhar(cliente);
        livreEm = horaInicio + cliente.getTempoAtendimento();

        if (cliente.isPrioridade()) {
            qtdPrioridade++;
            ultimoFoiPrioridade = true;
        } else {
            qtdNormal++;
            ultimoFoiPrioridade = false;
        }
    }

    public String getNome() {
        return nome;
    }

    public TipoGuiche getTipo() {
        return tipo;
    }

    public int getLivreEm() {
        return livreEm;
    }

    public int getQtdNormal() {
        return qtdNormal;
    }

    public int getQtdPrioridade() {
        return qtdPrioridade;
    }

    public int getTotal() {
        return qtdNormal + qtdPrioridade;
    }

    public boolean ultimoFoiPrioridade() {
        return ultimoFoiPrioridade;
    }

    public void mostrarHistorico() {
        System.out.println("\nHistorico - " + nome);
        historico.mostrar();
    }
}
