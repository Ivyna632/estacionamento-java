import java.util.Scanner;
import java.sql.Date;
import java.sql.Time;
import java.io.File;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        System.out.println("BEM-VINDO AO ESTACIONAMENTO");

        while (opcao != 10) {
            System.out.println("\n--------------------------------");
            System.out.println("        MENU PRINCIPAL");
            System.out.println("--------------------------------");
            System.out.println("1. Entrada de Veículo");
            System.out.println("2. Saída de Veículo");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); 

                if (opcao == 1) {
                    System.out.print("ID do Ticket: "); int idT = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Placa: "); String placa = scanner.nextLine();

                    // O ERRO costuma dar aqui se a classe Ticket não for achada
                    Ticket t = new Ticket(idT); 
                    t.setPlaca(placa);

                    System.out.println("Registrar entrada? (1-Sim / 2-Não)");
                    if(scanner.nextInt() == 1) {
                        long millis = System.currentTimeMillis();
                        t.entrarCarro(new Date(millis), new Time(millis));
                    }
                    if (t.registrarTicket()) System.out.println(">> Sucesso!");

                } else if (opcao == 2) {
                    System.out.print("ID do Ticket para sair: ");
                    int idFinalizar = scanner.nextInt();

                    Ticket ticket = new Ticket(idFinalizar);
                    
                    if(new File("tickets.txt").exists()) ticket = ticket.consultarTicket();
                    else ticket = null;

                    if (ticket != null) {
                        if (ticket.getStatusTicket()) {
                            long m = System.currentTimeMillis();
                            ticket.sairCarro(new Date(m), new Time(m));
                            ticket.atualizarTicketNoArquivo();
                            System.out.println(">> Saída registrada!");
                        } else System.out.println(">> Este carro já saiu.");
                    } else System.out.println(">> Ticket não encontrado.");
                
                } else if (opcao == 10) {
                    System.out.println("Saindo...");
                }

            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
                scanner.nextLine();
            }
        }
        scanner.close();
    }
}