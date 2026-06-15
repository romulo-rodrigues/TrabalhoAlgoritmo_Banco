import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        BancoAtendimento banco = new BancoAtendimento();
        int opcao;

        do {
            System.out.println("\n===== ATENDIMENTO BANCARIO =====");
            System.out.println("1 - Adicionar cliente");
            System.out.println("2 - Chamar proximo");
            System.out.println("3 - Ver filas");
            System.out.println("4 - Historico dos guiches");
            System.out.println("5 - Relatorio");
            System.out.println("6 - Inserir dados de exemplo");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            opcao = teclado.nextInt();

            if (opcao == 1) {
                System.out.print("Cliente prioritario? (1-sim / 0-nao): ");
                int tipo = teclado.nextInt();

                System.out.print("Horario de entrada (minutos): ");
                int entrada = teclado.nextInt();

                System.out.print("Tempo de atendimento (2 a 30): ");
                int tempo = teclado.nextInt();

                banco.adicionarCliente(tipo == 1, entrada, tempo);
            } else if (opcao == 2) {
                banco.chamarProximo();
            } else if (opcao == 3) {
                banco.mostrarFilas();
            } else if (opcao == 4) {
                banco.mostrarHistoricos();
            } else if (opcao == 5) {
                banco.relatorio();
            } else if (opcao == 6) {
                banco.dadosExemplo();
            } else if (opcao != 0) {
                System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);

        teclado.close();
    }
}
