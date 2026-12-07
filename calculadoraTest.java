import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    private Calculadora calc;

    @BeforeEach
    void setUp() {
        calc = new Calculadora();
    }

    @Test
    @DisplayName("Suma de dos reales positivos")
    void testSumaPositivos() {
        assertEquals(5.0, calc.suma(2.0, 3.0), 1e-9);
    }

    @Test
    @DisplayName("Resta de dos reales")
    void testResta() {
        assertEquals(-1.0, calc.resta(2.0, 3.0), 1e-9);
    }

    @Test
    @DisplayName("Multiplicacion de dos reales")
    void testMultiplicacion() {
        assertEquals(6.0, calc.multiplicacion(2.0, 3.0), 1e-9);
    }

    @Test
    @DisplayName("Division exacta")
    void testDivision() {
        assertEquals(2.0, calc.division(6.0, 3.0), 1e-9);
    }

    @Test
    @DisplayName("Division por cero lanza excepcion")
    void testDivisionPorCero() {
        assertThrows(ArithmeticException.class, () -> calc.division(5.0, 0.0));
    }

    @Test
    @DisplayName("Raiz cuadrada de 9 es 3")
    void testRaizCuadradaPerfecta() {
        assertEquals(3.0, calc.raizCuadrada(9.0), 1e-3);
    }

    @Test
    @DisplayName("Raiz cuadrada de 2 con precision mayor a 1e-3")
    void testRaizCuadradaNoPerfecta() {
        assertEquals(1.4142, calc.raizCuadrada(2.0), 1e-3);
    }

    @Test
    @DisplayName("Exponencial de 0 es 1")
    void testExponencialCero() {
        assertEquals(1.0, calc.exponencial(0.0), 1e-3);
    }

    @Test
    @DisplayName("Exponencial de 1 es e")
    void testExponencialUno() {
        assertEquals(2.71828, calc.exponencial(1.0), 1e-3);
    }
}