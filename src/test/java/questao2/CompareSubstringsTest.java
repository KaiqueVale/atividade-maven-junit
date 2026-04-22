package questao2;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CompareSubstringsTest {

    private static CompareSubstrings comparador;

    @BeforeAll
    static void inicializar() {
        comparador = new CompareSubstrings();
    }

    @Test
    void testeExemploDaQuestao() {
        String resultadoEsperado = "ava\nwel";
        assertEquals(resultadoEsperado, comparador.getSmallestAndLargest("welcometojava", 3));
    }

    @Test
    void testeTamanhoKMaiorQuePalavra() {
        assertThrows(IllegalArgumentException.class, () -> {
            comparador.getSmallestAndLargest("java", 5);
        });
    }

    @Test
    void testeTamanhoKZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            comparador.getSmallestAndLargest("java", 0);
        });
    }
}