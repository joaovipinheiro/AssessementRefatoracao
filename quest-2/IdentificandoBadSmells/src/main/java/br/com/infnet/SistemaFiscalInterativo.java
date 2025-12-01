package br.com.infnet;

import java.util.Scanner;

public class SistemaFiscalInterativo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continuar;

        System.out.println("=== SISTEMA DE EMISSÃO DE NOTAS ===");

        do {
            try {
                // 1. Coletando dados do usuário
                System.out.print("\nDigite o nome do Cliente: ");
                String nome = scanner.nextLine();

                System.out.print("Digite o Email do Cliente: ");
                String email = scanner.nextLine();

                System.out.print("Digite o Valor da Nota (ex: 500,50): ");
                // Nota: O Java usa vírgula ou ponto dependendo da configuração do seu PC.
                // Se der erro, tente usar vírgula.
                double valor = scanner.nextDouble();

                System.out.println("Selecione o Tipo:");
                System.out.println("1 - Simples");
                System.out.println("2 - Com Imposto");
                System.out.print("Digite o código do tipo: ");
                int tipoCodigo = scanner.nextInt();

                // Limpar o "buffer" do scanner (necessário após ler números e antes de ler texto novamente)
                scanner.nextLine();

                // 2. Criando e Processando a Nota
                Invoice invoice = new Invoice(nome, email, valor, tipoCodigo);
                System.out.println("\nProcessando...");
                invoice.process();

            } catch (Exception e) {
                System.out.println("\n[ERRO] Você digitou um valor inválido (ex: letra em campo de número).");
                scanner.nextLine(); // Limpa o scanner para não entrar em loop infinito
            }

            // 3. Perguntar se quer continuar
            System.out.print("\nDeseja emitir outra nota? (s/n): ");
            continuar = scanner.nextLine();

        } while (continuar.equalsIgnoreCase("s"));

        System.out.println("Sistema encerrado.");
        scanner.close();
    }
}