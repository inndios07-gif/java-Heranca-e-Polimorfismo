import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcao = -1;
        double valorIngresso = 60.0;

        do {
            System.out.println("\n===== COMPRA INGRESSO =====");
            System.out.println("1 - Meia Entrada");
            System.out.println("2 - Família");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Digite um número válido!");
                scanner.nextLine();
                continue;
            }

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1: {
                    System.out.println("\n===== FILMES EM CARTAZ =====");
                    System.out.println("1 - Vingadores: Doutor Destino");
                    System.out.println("2 - Duna: Parte Três");
                    System.out.println("3 - Jogos Vorazes: Amanhecer na Colheita");
                    System.out.print("Escolha o filme: ");

                    int escolhaFilme = scanner.nextInt();
                    scanner.nextLine();

                    String filmeMeia = "";

                    switch (escolhaFilme) {
                        case 1:
                            filmeMeia = "Vingadores: Doutor Destino";
                            break;

                        case 2:
                            filmeMeia = "Duna: Parte Três";
                            break;

                        case 3:
                            filmeMeia = "Jogos Vorazes: Amanhecer na Colheita";
                            break;

                        default:
                            System.out.println("Filme inválido!");
                            break;
                    }

                    if (escolhaFilme < 1 || escolhaFilme > 3) {
                        break;
                    }

                    System.out.println("Filme escolhido: " + filmeMeia);

                    double valorMeia = valorIngresso;

                    System.out.println("Valor do ingresso: R$ " + valorMeia);

                    System.out.print("O filme é legendado? (true/false): ");
                    boolean legendMeia = scanner.nextBoolean();

                    if (legendMeia) {
                        System.out.println("Legendado");
                    } else {
                        System.out.println("Dublado");
                    }

                    System.out.print("É estudante? (true/false): ");
                    boolean student = scanner.nextBoolean();

                    ticketHalf meia = new ticketHalf(
                            valorMeia, filmeMeia, legendMeia, student
                    );

                    try {
                        System.out.println("Valor da meia entrada: R$ "
                                + meia.getvalorTicket());

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

                    break;
                }

                case 2: {
                    System.out.println("\n===== FILMES EM CARTAZ =====");
                    System.out.println("1 - Vingadores: Doutor Destino");
                    System.out.println("2 - Duna: Parte Três");
                    System.out.println("3 - Jogos Vorazes: Amanhecer na Colheita");
                    System.out.print("Escolha o filme: ");

                    int escolhaFilme = scanner.nextInt();
                    scanner.nextLine();

                    String filmeFamilia="";

                    switch (escolhaFilme) {
                        case 1:
                            filmeFamilia = "Vingadores: Doutor Destino";
                            break;

                        case 2:
                            filmeFamilia = "Duna: Parte Três";
                            break;

                        case 3:
                            filmeFamilia = "Jogos Vorazes: Amanhecer na Colheita";
                            break;

                        default:
                            System.out.println("Filme inválido!");
                            break;
                    }

                    if (escolhaFilme < 1 || escolhaFilme > 3) {
                        break;
                    }

                    double valorFamilia = valorIngresso;

                    System.out.println("Filme escolhido: " + filmeFamilia);
                    System.out.println("Valor por pessoa: R$ " + valorFamilia);

                    System.out.print("O filme é legendado? (true/false): ");
                    boolean legendFamilia = scanner.nextBoolean();

                    if (legendFamilia) {
                        System.out.println("Legendado");
                    } else {
                        System.out.println("Dublado");
                    }

                    System.out.print("Quantidade de pessoas: ");
                    int pessoas = scanner.nextInt();

                    if (pessoas <= 0) {
                        System.out.println("Quantidade de pessoas inválida!");
                        break;
                    }

                    ticketFamily familia = new ticketFamily(
                            valorFamilia, filmeFamilia, legendFamilia, pessoas
                    );

                    System.out.println("Valor do ingresso família: R$ "
                            + familia.getvalorTicket());

                    break;
                }

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}