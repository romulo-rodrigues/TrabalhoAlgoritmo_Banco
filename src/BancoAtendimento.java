public class BancoAtendimento {
    private Fila filaPrioridade;
    private Fila filaNormal;
    private Guiche[] guiches;
    private RegistroAtendimento[] atendidos;
    private int totalAtendidos;
    private int proximoId;

    public BancoAtendimento() {
        filaPrioridade = new Fila();
        filaNormal = new Fila();

        guiches = new Guiche[3];
        guiches[0] = new Guiche("Preferencial", TipoGuiche.PREFERENCIAL);
        guiches[1] = new Guiche("Geral 1", TipoGuiche.GERAL);
        guiches[2] = new Guiche("Geral 2", TipoGuiche.GERAL);

        atendidos = new RegistroAtendimento[100];
        totalAtendidos = 0;
        proximoId = 1;
    }

    public void adicionarCliente(boolean prioridade, int horaEntrada, int tempoAtendimento) {
        if (tempoAtendimento < 2 || tempoAtendimento > 30) {
            System.out.println("Tempo invalido. Digite entre 2 e 30 minutos.");
            return;
        }

        RegistroAtendimento cliente = new RegistroAtendimento(proximoId, prioridade, horaEntrada, tempoAtendimento);
        proximoId++;

        if (prioridade) {
            filaPrioridade.inserir(cliente);
        } else {
            filaNormal.inserir(cliente);
        }

        System.out.println("Cliente cadastrado: " + cliente.getId() + " - " + cliente.getTipo());
    }

    public void chamarProximo() {
        if (filaPrioridade.vazia() && filaNormal.vazia()) {
            System.out.println("Nao tem cliente aguardando.");
            return;
        }

        Guiche guiche = pegarGuicheLivre();
        RegistroAtendimento cliente = pegarCliente(guiche);

        if (cliente == null) {
            System.out.println("Esse guiche nao pode atender agora. Tente chamar novamente depois.");
            return;
        }

        int inicio = guiche.getLivreEm();
        if (cliente.getHoraEntrada() > inicio) {
            inicio = cliente.getHoraEntrada();
        }

        guiche.atender(cliente, inicio);
        atendidos[totalAtendidos] = cliente;
        totalAtendidos++;

        System.out.println("\nChamado:");
        cliente.mostrar();
    }

    private Guiche pegarGuicheLivre() {
        Guiche escolhido = guiches[0];

        for (int i = 1; i < guiches.length; i++) {
            if (guiches[i].getLivreEm() < escolhido.getLivreEm()) {
                escolhido = guiches[i];
            }
        }

        return escolhido;
    }

    private RegistroAtendimento pegarCliente(Guiche guiche) {
        if (guiche.getTipo() == TipoGuiche.PREFERENCIAL) {
            return filaPrioridade.remover();
        }

        if (guiche.ultimoFoiPrioridade()) {
            if (!filaNormal.vazia()) {
                return filaNormal.remover();
            }
            return filaPrioridade.remover();
        }

        if (!filaPrioridade.vazia()) {
            return filaPrioridade.remover();
        }

        return filaNormal.remover();
    }

    public void mostrarFilas() {
        filaPrioridade.mostrar("Fila prioridade");
        filaNormal.mostrar("Fila normal");
    }

    public void mostrarHistoricos() {
        for (int i = 0; i < guiches.length; i++) {
            guiches[i].mostrarHistorico();
        }
    }

    public void relatorio() {
        System.out.println("\n========== RELATORIO ==========");
        System.out.println("Total de atendimentos: " + totalAtendidos);

        for (int i = 0; i < guiches.length; i++) {
            System.out.println("\n" + guiches[i].getNome());
            System.out.println("Total: " + guiches[i].getTotal());
            System.out.println("Normal: " + guiches[i].getQtdNormal());
            System.out.println("Prioritario: " + guiches[i].getQtdPrioridade());
        }

        mostrarMedias();
        mostrarOrdenadoPorEspera();
        mostrarOrdenadoPorHora();
    }

    private void mostrarMedias() {
        int somaGeral = 0;
        int somaNormal = 0;
        int somaPrioridade = 0;
        int qtdNormal = 0;
        int qtdPrioridade = 0;

        for (int i = 0; i < totalAtendidos; i++) {
            somaGeral += atendidos[i].getTempoEspera();

            if (atendidos[i].isPrioridade()) {
                somaPrioridade += atendidos[i].getTempoEspera();
                qtdPrioridade++;
            } else {
                somaNormal += atendidos[i].getTempoEspera();
                qtdNormal++;
            }
        }

        System.out.println("\nMedias de espera");
        System.out.println("Geral: " + media(somaGeral, totalAtendidos));
        System.out.println("Prioritarios: " + media(somaPrioridade, qtdPrioridade));
        System.out.println("Normais: " + media(somaNormal, qtdNormal));
    }

    private double media(int soma, int qtd) {
        if (qtd == 0) {
            return 0;
        }
        return (double) soma / qtd;
    }

    private void mostrarOrdenadoPorEspera() {
        RegistroAtendimento[] copia = copiarAtendidos();
        QuickSort.ordenar(copia, totalAtendidos, QuickSort.POR_ESPERA);

        System.out.println("\nOrdem por tempo de espera");
        mostrarVetor(copia);
    }

    private void mostrarOrdenadoPorHora() {
        RegistroAtendimento[] copia = copiarAtendidos();
        QuickSort.ordenar(copia, totalAtendidos, QuickSort.POR_HORA_INICIO);

        System.out.println("\nOrdem cronologica de atendimento");
        mostrarVetor(copia);
    }

    private RegistroAtendimento[] copiarAtendidos() {
        RegistroAtendimento[] copia = new RegistroAtendimento[totalAtendidos];

        for (int i = 0; i < totalAtendidos; i++) {
            copia[i] = atendidos[i];
        }

        return copia;
    }

    private void mostrarVetor(RegistroAtendimento[] vetor) {
        if (vetor.length == 0) {
            System.out.println("Nenhum atendimento realizado.");
            return;
        }

        for (int i = 0; i < vetor.length; i++) {
            vetor[i].mostrar();
        }
    }

    public void dadosExemplo() {
        adicionarCliente(true, 0, 10);
        adicionarCliente(false, 1, 8);
        adicionarCliente(true, 2, 5);
        adicionarCliente(false, 3, 12);
        adicionarCliente(false, 4, 7);
        adicionarCliente(true, 5, 6);
        adicionarCliente(false, 6, 15);
        adicionarCliente(true, 7, 9);
    }
}
