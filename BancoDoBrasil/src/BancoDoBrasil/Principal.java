package BancoDoBrasil;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Conta> contas = new ArrayList<>();
        int proximoNumero = 11;
        int opcao;

        do {
            System.out.println("\nMenu Principal:");
            System.out.println("1. Criar Conta");
            System.out.println("2. Realizar Depósito");
            System.out.println("3. Realizar Saque");
            System.out.println("4. Realizar Transferência");
            System.out.println("5. Listar Contas");
            System.out.println("6. Calcular Total de Tributos");
            System.out.println("7. Sair");
            System.out.println("\n");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> {
                    System.out.print("Nome do cliente: ");
                    String nome = sc.nextLine();

                    System.out.println("Tipo de conta: (1) Corrente | (2) Poupança");
                    int tipo = sc.nextInt();

                    Conta conta;
                    if (tipo == 1) {
                        conta = new ContaCorrente(proximoNumero++, nome);
                    } else {
                        conta = new ContaPoupanca(proximoNumero++, nome);
                    }

                    contas.add(conta);
                    System.out.println("Conta criada com sucesso! Número: " + conta.getNumero());
                }

                case 2 -> {
                    System.out.print("Número da conta: ");
                    int numero = sc.nextInt();
                    Conta conta = buscarConta(contas, numero);
                    if (conta != null) {
                        System.out.print("Valor do depósito: ");
                        double valor = sc.nextDouble();
                        conta.depositar(valor);
                    } else {
                        System.out.println("Conta não encontrada");
                    }
                }

                case 3 -> {
                    System.out.print("Número da conta: ");
                    int numero = sc.nextInt();
                    Conta conta = buscarConta(contas, numero);
                    if (conta != null) {
                        System.out.print("Valor do saque: ");
                        double valor = sc.nextDouble();
                        conta.sacar(valor);
                    } else {
                        System.out.println("Conta não encontrada");
                    }
                }

                case 4 -> {
                    System.out.print("Conta origem: ");
                    int origemNum = sc.nextInt();
                    System.out.print("Conta destino: ");
                    int destinoNum = sc.nextInt();
                    System.out.print("Valor da transferência: ");
                    double valor = sc.nextDouble();

                    Conta origem = buscarConta(contas, origemNum);
                    Conta destino = buscarConta(contas, destinoNum);

                    if (origem != null && destino != null) {
                        origem.transferir(destino, valor);
                    } else {
                        System.out.println("Conta origem ou destino inválida");
                    }
                }

                case 5 -> {
                    System.out.println("Lista de Contas - Banco do Brasil ");
                    for (Conta c : contas) {
                        System.out.println(c);
                    }
                }

                case 6 -> {
                    double totalTributos = 0.0;
                    for (Conta c : contas) {
                        if (c instanceof ITributavel trib) {
                            totalTributos += trib.calculaTributos();
                        }
                    }
                    System.out.println("Total de tributos a recolher: R$" + String.format("%.2f", totalTributos));
                }

                case 7 -> System.out.println("Encerrando o sistema do Banco do Brasil. Até logo!");

                default -> System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 7);

        sc.close();
    }

    private static Conta buscarConta(ArrayList<Conta> contas, int numero) {
        for (Conta c : contas) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }
}
