package br.com.infnet;

/**
 * 2. Subclasse para Documentos PDF: Implementa o comportamento específico de impressão para PDF.
 */
public class PdfDocument extends Document {

    @Override
    public void print() {
        System.out.println("Printing PDF: Specialized PDF handling logic executed.");
    }
}
