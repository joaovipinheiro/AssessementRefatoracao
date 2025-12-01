package br.com.infnet;

/**
 * 1. Classe Abstrata Base: Define o contrato 'print()' que todas as subclasses devem implementar.
 */
public abstract class Document {

    // O campo 'type' e o bloco if/else foram removidos.
    // Agora, a própria classe base dita o comportamento esperado (abstrato).
    public abstract void print();
}

