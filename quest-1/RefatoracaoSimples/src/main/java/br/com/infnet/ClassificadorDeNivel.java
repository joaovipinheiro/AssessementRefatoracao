package br.com.infnet;

public class ClassificadorDeNivel {

    // Constantes para evitar "Magic Numbers" e facilitar manutenção
    private static final int LIMITE_ALTO = 10;
    private static final int CASO_ESPECIAL_ERRO = -9999;

    // Enum para representar os resultados, tornando o retorno tipado e seguro
    public enum Categoria {
        ALTO,
        MEDIO,
        BAIXO,
        CASO_RARO
    }

    /**
     * Avalia o número fornecido e retorna a categoria correspondente.
     * Foca apenas na regra de negócio, sem efeitos colaterais (print).
     */
    public Categoria classificar(int valor) {
        if (valor == CASO_ESPECIAL_ERRO) {
            return Categoria.CASO_RARO;
        }

        if (valor > LIMITE_ALTO) {
            return Categoria.ALTO;
        }

        // Novo comportamento solicitado
        if (valor == LIMITE_ALTO) {
            return Categoria.MEDIO;
        }

        return Categoria.BAIXO;
    }

    /**
     * Método responsável apenas pela "View" (impressão), delegando a lógica.
     */
    public void imprimirRelatorio(int valor) {
        Categoria resultado = classificar(valor);
        System.out.println(resultado.toString());
    }
}