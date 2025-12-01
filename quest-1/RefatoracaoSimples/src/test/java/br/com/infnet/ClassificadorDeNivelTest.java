package br.com.infnet;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ClassificadorDeNivelTest {

    private final ClassificadorDeNivel classificador = new ClassificadorDeNivel();

    @Test
    void deveRetornarAltoParaValorMaiorQueDez() {
        // Cenário: Valor 11 (maior que 10)
        assertEquals(ClassificadorDeNivel.Categoria.ALTO, classificador.classificar(11));
    }

    @Test
    void deveRetornarBaixoParaValorMenorQueDez() {
        // Cenário: Valor 5 (menor que 10)
        assertEquals(ClassificadorDeNivel.Categoria.BAIXO, classificador.classificar(5));
    }

    @Test
    void deveRetornarMedioParaValorIgualADez() {
        // Cenário: Valor 10 (exatamente 10 - NOVO REQUISITO)
        assertEquals(ClassificadorDeNivel.Categoria.MEDIO, classificador.classificar(10));
    }

    @Test
    void deveRetornarCasoRaroParaMenos9999() {
        // Cenário: Valor -9999 (caso de borda específico)
        assertEquals(ClassificadorDeNivel.Categoria.CASO_RARO, classificador.classificar(-9999));
    }
}