import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double saldo = 500000;
        System.out.println("Digite seu nome: ");
        String nome = input.nextLine();
        String menssagem = """ 
                ==========================================
                Bem-vindo(a), a sua conta %s !
                
                Nome :              %s
                Saldo :             R$ %,.2f
                Tipo de Conta :     Poupança
                
                ==========================================""".formatted(nome, nome, saldo);
        System.out.println(menssagem);
        while(true){
            System.out.println("1 - CONSULTAR SALDO");
            System.out.println("2 - SACAR DINHEIRO");
            System.out.println("3 - TRANSFERIR VALOR");
            System.out.println("4 - SAIR\n");
            System.out.print("SELECIONE A OPÇÃO DESEJADA:\n ");
            int opcao = input.nextInt();


            switch (opcao) {
                case 1:

                    System.out.printf("Seu saldo e de:  R$ %,.2f", saldo);
                    break;


                case 2:
                    System.out.println("Digite o valor deseja retirar ou digite 0 para retornar ao menu.");
                    double valorRetirar = input.nextDouble();

                    if (valorRetirar == 0) {
                        System.out.println("Retornando ao menu...\n");
                        break;
                    }

                    while (valorRetirar > saldo) {
                        System.out.println("Valor insuficiente!Tente novamente:");
                        valorRetirar = input.nextDouble();
                    }

                    if (valorRetirar <= saldo) {
                        System.out.printf("Saque realizado com sucesso! Valor a receber: R$ %,.2f\n", valorRetirar);
                    }
                    saldo = saldo - valorRetirar;
                    break;


                case 3:
                    System.out.println("Digite o valor deseja transferir ou 0 para retornar ao menu.");
                    double valorTransferir = input.nextDouble();


                    if (valorTransferir == 0) {
                        System.out.println("Retornando ao menu...\n");
                        break;
                    }

                    while (valorTransferir > saldo) {
                        System.out.println("Valor insuficiente! Tente novamente:");
                        valorTransferir = input.nextDouble();
                    }
                    input.nextLine();

                    if (valorTransferir <= saldo) {
                        System.out.println("Digite para que deseja realizar a transferência");
                        String nomeReceber = input.nextLine();
                        String menssagemReceber = """
                                ======================================
                                VALOR DA TRANSFERÊNCIA = R$ %,.2f   
                                DE = %s
                                PARA =  %s
                                ======================================\n\n\n""".formatted(valorTransferir, nome, nomeReceber);
                        System.out.printf(menssagemReceber);
                    }


                    saldo = saldo - valorTransferir;
                    break;
                case 4:
                    System.out.println("Saindo da conta...");
                    System.out.println("Sessão encerrada!");
                    return;
                default:
                    System.out.println("Opção inválida!");

            }
        }

        }
    }
