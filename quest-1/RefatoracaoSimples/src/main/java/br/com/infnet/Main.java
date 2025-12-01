package br.com.infnet;

public class Main {

    public static void main(String[] args) {
        // Instancia a classe refatorada
        ClassificadorDeNivel sistema = new ClassificadorDeNivel();

        System.out.println("=== Iniciando Testes Manuais no Console ===\n");

        // Cenário 1: Valor Alto (> 10)
        System.out.print("Testando valor 15: ");
        sistema.imprimirRelatorio(15);

        // Cenário 2: Valor Baixo (< 10)
        System.out.print("Testando valor 5:  ");
        sistema.imprimirRelatorio(5);

        // Cenário 3: Valor Médio (== 10) -> O NOVO COMPORTAMENTO
        System.out.print("Testando valor 10: ");
        sistema.imprimirRelatorio(10);

        // Cenário 4: Caso Raro (== -9999)
        System.out.print("Testando valor -9999: ");
        sistema.imprimirRelatorio(-9999);

        System.out.println("\n=== Fim da Execução ===");
    }
}

