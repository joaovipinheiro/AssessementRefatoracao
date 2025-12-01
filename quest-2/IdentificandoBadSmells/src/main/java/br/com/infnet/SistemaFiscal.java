package br.com.infnet;

public class SistemaFiscal {
    public static void main(String[] args) {
        // Cenário 1: Nota Simples (Antigo type 1)
        System.out.println(">>> Teste 1: Nota Simples");
        Invoice n1 = new Invoice("João da Silva", "joao@email.com", 500.00, 1);
        n1.process();

        // Cenário 2: Nota Com Imposto (Antigo type 2)
        System.out.println("\n>>> Teste 2: Nota Com Imposto");
        Invoice n2 = new Invoice("Empresa X", "contato@x.com", 1200.50, 2);
        n2.process();

        // Cenário 3: Teste de robustez (Email Nulo - Causava CRASH no código original)
        System.out.println("\n>>> Teste 3: Email Nulo (Validação de Correção de Bug)");
        Invoice n3 = new Invoice("Cliente Sem Email", null, 300.00, 1);
        n3.process();

        // Cenário 4: Tipo Desconhecido (Código que não existe no Enum)
        System.out.println("\n>>> Teste 4: Tipo Inválido");
        Invoice n4 = new Invoice("Hacker", "hacker@teste.com", 0.00, 99);
        n4.process();
    }
}
