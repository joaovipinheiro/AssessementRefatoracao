package br.com.infnet;

public class Invoice {
    // Encapsulamento básico adicionado (Bad Smell: Public Fields resolvido parcialmente)
    private String clientName;
    private String clientEmail;
    private double amount;
    private InvoiceType type; // Agora usamos o Enum, não um int

    public Invoice(String name, String email, double amount, int typeCode) {
        this.clientName = name;
        this.clientEmail = email;
        this.amount = amount;
        this.type = InvoiceType.fromCode(typeCode);
    }

    // Método extraído para resolver a Violação de SRP (envio de email)
    // Em um cenário ideal, isso iria para uma classe 'EmailService'
    private void enviarPorEmail(String conteudo) {
        // Correção do Bug de NullPointerException
        if (clientEmail == null || !clientEmail.contains("@")) {
            System.out.println("Email inválido. Falha no envio para: " + clientEmail);
            return;
        }
        System.out.println("Enviando email para: " + clientEmail);
        System.out.println("Conteúdo:\n" + conteudo);
    }

    public void process() {
        // Bad Smell 'Dead Code' removido (lógica do -1 está contida no Enum se necessário, mas oculta aqui)

        // Lógica de apresentação do console
        System.out.println("--- NOTA FISCAL ---");
        System.out.println("Cliente: " + clientName);
        System.out.println("Valor: R$ " + amount);

        // Bad Smell 'Duplicated Code' e 'Magic Numbers' ELIMINADOS:
        // A lógica de "Qual é o nome do tipo?" agora pertence ao Enum.
        System.out.println("Tipo: " + type.getDescription());
        System.out.println("---------------------");

        // Construção do corpo do email
        String nota = "--- NOTA FISCAL ---\n" +
                "Cliente: " + clientName + "\n" +
                "Valor: R$ " + amount + "\n" +
                "Tipo: " + type.getDescription() + "\n" + // Reutilização limpa
                "---------------------";

        enviarPorEmail(nota);
    }
}