public class RegistroAtendimento {
    private int id;
    private boolean prioridade;
    private int horaEntrada;
    private int tempoAtendimento;
    private int horaInicio;
    private int tempoEspera;
    private String guiche;

    public RegistroAtendimento(int id, boolean prioridade, int horaEntrada, int tempoAtendimento) {
        this.id = id;
        this.prioridade = prioridade;
        this.horaEntrada = horaEntrada;
        this.tempoAtendimento = tempoAtendimento;
        this.horaInicio = -1;
        this.tempoEspera = 0;
        this.guiche = "";
    }

    public void iniciarAtendimento(int horaInicio, String guiche) {
        this.horaInicio = horaInicio;
        this.guiche = guiche;
        this.tempoEspera = horaInicio - horaEntrada;
    }

    public int getId() {
        return id;
    }

    public boolean isPrioridade() {
        return prioridade;
    }

    public int getHoraEntrada() {
        return horaEntrada;
    }

    public int getTempoAtendimento() {
        return tempoAtendimento;
    }

    public int getHoraInicio() {
        return horaInicio;
    }

    public int getTempoEspera() {
        return tempoEspera;
    }

    public String getGuiche() {
        return guiche;
    }

    public String getTipo() {
        if (prioridade) {
            return "Prioritario";
        }
        return "Normal";
    }

    public void mostrar() {
        System.out.println("Cliente " + id +
                " | " + getTipo() +
                " | chegou: " + horaEntrada +
                " | inicio: " + horaInicio +
                " | espera: " + tempoEspera +
                " | duracao: " + tempoAtendimento +
                " | guiche: " + guiche);
    }
}
