package br.com.infnet;

/**
 * 4. Subclasse para Documentos Desconhecidos/Genéricos (ou para o comportamento "catch-all").
 * Isso resolve o antigo 'else' do bloco if/else.
 */
public class UnknownDocument extends Document {

    @Override
    public void print() {
        System.out.println("Unknown Format: Cannot print document.");
    }
}
