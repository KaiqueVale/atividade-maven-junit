package questao1;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalendarDayTest {

    private static CalendarDay calendario;

    @BeforeAll
    static void inicializar() {
        calendario = new CalendarDay();
    }

    @Test
    void testeDataCorreta() {
        assertEquals("WEDNESDAY", calendario.findDay(22, 4, 2026));
    }

    @Test
    void testeMesInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            calendario.findDay(15, 13, 2026);
        });
    }

    @Test
    void testeDiaInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            calendario.findDay(30, 2, 2026);
        });
    }
}
