package questao3;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidateIPTest {

    private static ValidateIP validador;

    @BeforeAll
    static void inicializar() {
        validador = new ValidateIP();
    }

    @Test
    void testeIpValido() {
        assertTrue(validador.validate("192.168.0.1"));
        assertTrue(validador.validate("255.255.255.255"));
        assertTrue(validador.validate("0.0.0.0"));
    }

    @Test
    void testeIpInvalido() {
        assertFalse(validador.validate("256.10.10.10"));
        assertFalse(validador.validate("192.168.1"));
        assertFalse(validador.validate("abc.def.ghi.jkl"));
    }

    @Test
    void testeTratamentoErroNulo() {
        assertThrows(IllegalArgumentException.class, () -> {
            validador.validate(null);
        });
    }

    @Test
    void testeTratamentoErroVazio() {
        assertThrows(IllegalArgumentException.class, () -> {
            validador.validate("");
        });
    }
}