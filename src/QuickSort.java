public class QuickSort {
    public static final int POR_ESPERA = 1;
    public static final int POR_HORA_INICIO = 2;

    public static void ordenar(RegistroAtendimento[] vetor, int qtd, int criterio) {
        quick(vetor, 0, qtd - 1, criterio);
    }

    private static void quick(RegistroAtendimento[] vetor, int ini, int fim, int criterio) {
        if (ini < fim) {
            int p = separar(vetor, ini, fim, criterio);
            quick(vetor, ini, p - 1, criterio);
            quick(vetor, p + 1, fim, criterio);
        }
    }

    private static int separar(RegistroAtendimento[] vetor, int ini, int fim, int criterio) {
        RegistroAtendimento pivo = vetor[fim];
        int i = ini - 1;

        for (int j = ini; j < fim; j++) {
            if (comparar(vetor[j], pivo, criterio) <= 0) {
                i++;
                trocar(vetor, i, j);
            }
        }

        trocar(vetor, i + 1, fim);
        return i + 1;
    }

    private static int comparar(RegistroAtendimento a, RegistroAtendimento b, int criterio) {
        if (criterio == POR_ESPERA) {
            return a.getTempoEspera() - b.getTempoEspera();
        }
        return a.getHoraInicio() - b.getHoraInicio();
    }

    private static void trocar(RegistroAtendimento[] vetor, int i, int j) {
        RegistroAtendimento aux = vetor[i];
        vetor[i] = vetor[j];
        vetor[j] = aux;
    }
}
