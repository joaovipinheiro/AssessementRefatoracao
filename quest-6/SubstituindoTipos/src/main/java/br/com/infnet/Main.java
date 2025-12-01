package br.com.infnet;

public class Main {

    public static void main(String[] args) {
        // O poder do POLIMORFISMO:
        // Todas as referências são do tipo Document (a classe base),
        // mas os objetos instanciados são das subclasses específicas.

        Document doc1 = new PdfDocument();
        Document doc2 = new HtmlDocument();
        Document doc3 = new UnknownDocument();

        // ---------------------------------------------------------------------------------
        // Invocando o comportamento:
        // O Java determina qual método print() chamar em tempo de execução
        // (late binding) com base no tipo real do objeto, não no tipo da referência.
        // ---------------------------------------------------------------------------------

        System.out.println("--- Execução Polimórfica ---");

        System.out.print("doc1 (PDF): ");
        doc1.print(); // Chama PdfDocument.print()

        System.out.print("doc2 (HTML): ");
        doc2.print(); // Chama HtmlDocument.print()

        System.out.print("doc3 (Unknown): ");
        doc3.print(); // Chama UnknownDocument.print()

        System.out.println("---------------------------");

        // Demonstração da Extensibilidade: Se um novo tipo (ex: DocXDocument) fosse adicionado,
        // o método main() acima NÃO PRECISARIA ser modificado, apenas instanciar o novo tipo.
    }
}