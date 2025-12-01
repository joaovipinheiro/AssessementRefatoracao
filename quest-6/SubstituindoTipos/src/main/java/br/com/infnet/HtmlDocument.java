package br.com.infnet;

/**
 * 3. Subclasse para Documentos HTML: Implementa o comportamento específico de impressão para HTML.
 */
public class HtmlDocument extends Document {

    @Override
    public void print() {
        System.out.println("Printing HTML: Specialized HTML rendering logic executed.");
    }
}
