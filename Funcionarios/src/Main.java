
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Vendedor vendedor = new Vendedor(
                "Lucas",
                "lucas@gmail.com",
                "78945",
                true,
                false,
                0,
                0.0
        );
        Gerente gerente = new Gerente(
                "Carlos",
                "carlos@gmail.com",
                true,
                "123456",
                false,
                vendedor.getQuantidadeVendas(),
                vendedor.getTotalVendas()

        );

        Atendente atendente = new Atendente(
                "Rafael",
                "rafael@gmail.com",
                "0258",
                false,
                0.0,
                0
        );


        int opcao = -1;
        int opcao2 = -1;

        do {
            // MENU PRINCIPAL
            System.out.println("\n===== SISTEMA GERAL =====");
            System.out.println("1 - Gerente");
            System.out.println("2 - Vendedor");
            System.out.println("3 - Atendente");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Digite uma opção válida!");
                scanner.nextLine();
                continue;
            }

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                // MENU GERENTE
                case 1: {

                    opcao2 = -1;

                    do {
                        System.out.println("\n===== SISTEMA GERENTE =====");
                        System.out.println("1 - Realizar Login");
                        System.out.println("2 - Consultar Vendas");
                        System.out.println("3 - Gerar Relatório Financeiro");
                        System.out.println("4 - Alterar Dados");
                        System.out.println("5 - Alterar Senha");
                        System.out.println("6 - Realizar Logoff");
                        System.out.println("0 - Voltar ao Menu Principal");
                        System.out.print("Escolha uma opção: ");

                        if (!scanner.hasNextInt()) {
                            System.out.println("Digite uma opção válida!");
                            scanner.nextLine();
                            continue;
                        }

                        opcao2 = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcao2) {

                            case 1: {
                                System.out.println("\n===== LOGIN GERENTE =====");

                                System.out.print("Digite seu email: ");
                                String email = scanner.nextLine();

                                System.out.print("Digite sua senha: ");
                                String senha = scanner.nextLine();

                                gerente.realizaLogin(email, senha);
                                break;
                            }

                            case 2: {
                                gerente.consultarVendas();
                                break;
                            }

                            case 3: {
                                gerente.gerarRelatorioFinanceiro();
                                break;
                            }

                            case 4: {
                                System.out.println("\n===== ALTERAR DADOS =====");

                                System.out.print("Digite o novo nome: ");
                                String novoNome = scanner.nextLine();

                                System.out.print("Digite o novo email: ");
                                String novoEmail = scanner.nextLine();

                                gerente.alterarDados(novoNome, novoEmail);
                                break;
                            }

                            case 5: {
                                System.out.println("\n===== ALTERAR SENHA =====");

                                System.out.print("Digite a senha atual: ");
                                String senhaAtual = scanner.nextLine();

                                System.out.print("Digite a nova senha: ");
                                String novaSenha = scanner.nextLine();

                                gerente.alterarSenha(senhaAtual, novaSenha);
                                break;
                            }

                            case 6: {
                                gerente.realizalogoff();
                                break;
                            }

                            case 0: {
                                gerente.realizalogoff();
                                System.out.println("Voltando ao menu principal...");
                                break;
                            }

                            default: {
                                System.out.println("Opção inválida!");
                                break;
                            }
                        }



                    } while (opcao2 != 0);

                    break;
                }

                // MENU VENDEDOR
                case 2: {
                    do {
                        System.out.println("\n===== SISTEMA VENDEDOR =====");
                        System.out.println("1 - Realizar Login");
                        System.out.println("2 - Registrar Venda");
                        System.out.println("3 - Consultar Vendas");
                        System.out.println("4 - Alterar Dados");
                        System.out.println("5 - Alterar Senha");
                        System.out.println("6 - Realizar Logoff");
                        System.out.println("0 - Voltar ao Menu Principal");
                        System.out.print("Escolha uma opção: ");

                        if (!scanner.hasNextInt()) {
                            System.out.println("Digite uma opção válida!");
                            scanner.nextLine();
                            continue;
                        }

                        opcao2 = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcao2) {

                            case 1: {
                                System.out.println("\n===== LOGIN VENDEDOR =====");

                                System.out.print("Digite seu email: ");
                                String email = scanner.nextLine();

                                System.out.print("Digite sua senha: ");
                                String senha = scanner.nextLine();

                                vendedor.realizaLogin(email, senha);
                                break;
                            }

                            case 2: {
                                System.out.println("\n===== REGISTRAR VENDA =====");

                                System.out.print("Digite o valor da venda: R$ ");

                                if (!scanner.hasNextDouble()) {
                                    System.out.println("Valor inválido!");
                                    scanner.nextLine();
                                    break;
                                }

                                double valor = scanner.nextDouble();
                                scanner.nextLine();

                                vendedor.registrarVenda(valor);

                                gerente.atualizarVendas(
                                        vendedor.getQuantidadeVendas(),
                                        vendedor.getTotalVendas()
                                );
                                break;
                            }

                            case 3: {
                                vendedor.consultarVendas();
                                break;
                            }

                            case 4: {
                                System.out.println("\n===== ALTERAR DADOS =====");

                                System.out.print("Digite o novo nome: ");
                                String novoNome = scanner.nextLine();

                                System.out.print("Digite o novo email: ");
                                String novoEmail = scanner.nextLine();

                                vendedor.alterarDados(novoNome, novoEmail);
                                break;
                            }

                            case 5: {
                                System.out.println("\n===== ALTERAR SENHA =====");

                                System.out.print("Digite a senha atual: ");
                                String senhaAtual = scanner.nextLine();

                                System.out.print("Digite a nova senha: ");
                                String novaSenha = scanner.nextLine();

                                vendedor.alterarSenha(senhaAtual, novaSenha);
                                break;
                            }

                            case 6: {
                                vendedor.realizalogoffVend();
                                break;
                            }

                            case 0: {
                                vendedor.realizalogoffVend();
                                System.out.println("Voltando ao menu principal...");
                                break;
                            }

                            default: {
                                System.out.println("Opção inválida!");
                                break;
                            }
                        }



                    } while (opcao2 != 0);

                    break;
                }

                // MENU ATENDENTE
                case 3: {
                    do {
                        System.out.println("\n===== SISTEMA ATENDENTE =====");
                        System.out.println("1 - Realizar Login");
                        System.out.println("2 - Registrar Pagamentos");
                        System.out.println("3 - Consultar Pagamentos");
                        System.out.println("4 - Fechar Caixa");
                        System.out.println("5 - Alterar Dados");
                        System.out.println("6 - Alterar Senha");
                        System.out.println("7 - Realizar Logoff");
                        System.out.println("0 - Voltar ao Menu Principal");
                        System.out.print("Escolha uma opção: ");

                        if (!scanner.hasNextInt()) {
                            System.out.println("Digite uma opção válida!");
                            scanner.nextLine();
                            continue;
                        }

                        opcao2 = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcao2) {

                            case 1: {
                                System.out.println("\n===== LOGIN ATENDENTE =====");

                                System.out.print("Digite seu email: ");
                                String email = scanner.nextLine();

                                System.out.print("Digite sua senha: ");
                                String senha = scanner.nextLine();

                                atendente.realizaLoginAtend(email, senha);
                                break;
                            }

                            case 2: {
                                System.out.println("\n===== REGISTRAR PAGAMENTOS =====");

                                System.out.print("Digite o valor do Pagamento: R$ ");

                                if (!scanner.hasNextDouble()) {
                                    System.out.println("Valor inválido!");
                                    scanner.nextLine();
                                    break;
                                }

                                double valor = scanner.nextDouble();
                                scanner.nextLine();

                                atendente.receberPagamentos(valor);

                                break;
                            }

                            case 3: {
                                atendente.consultarPagamentos();
                                break;
                            }

                            case 4: {
                                atendente.fecharCaixa();
                                break;
                            }

                            case 5: {
                                System.out.println("\n===== ALTERAR DADOS =====");

                                System.out.print("Digite o novo nome: ");
                                String novoNome = scanner.nextLine();

                                System.out.print("Digite o novo email: ");
                                String novoEmail = scanner.nextLine();

                                atendente.alterarDadosAtend(novoNome, novoEmail);
                                break;
                            }

                            case 6: {
                                System.out.println("\n===== ALTERAR SENHA =====");

                                System.out.print("Digite a senha atual: ");
                                String senhaAtual = scanner.nextLine();

                                System.out.print("Digite a nova senha: ");
                                String novaSenha = scanner.nextLine();

                                atendente.alterarSenhaAtend(senhaAtual, novaSenha);
                                break;
                            }

                            case 7: {
                                atendente.realizalogoffAtend();
                                break;
                            }

                            case 0: {
                                atendente.realizalogoffAtend();
                                System.out.println("Voltando ao menu principal...");
                                break;
                            }

                            default: {
                                System.out.println("Opção inválida!");
                                break;
                            }
                        }



                    } while (opcao2 != 0);

                    break;
                }

                // SAIR DO SISTEMA
                case 0: {
                    gerente.realizalogoff();
                    System.out.println("Encerrando o sistema...");
                    break;
                }

                default: {
                    System.out.println("Opção inválida!");
                    break;
                }
            }

        } while (opcao != 0);

        scanner.close();
    }
}