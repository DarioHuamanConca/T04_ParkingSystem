import com.parking.system.CalculadoraTarifa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//====================
// PRUEBAS UNITARIAS CON PATRON AAA: ARRANGE → ACT → ASSERT.
//====================
class CalculadoraTarifaTest {

    private CalculadoraTarifa calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraTarifa();
    }

    @Test
    void debeCobrarUnaHoraDeAutoConSesentaMinutos() {
        // Arrange
        String tipo = "AUTO";
        int minutos = 60;
        boolean frecuente = false;

        // Act
        double resultado = calculadora.calcular(tipo, minutos, frecuente);

        // Assert
        assertEquals(5.0, resultado);
    }

    @Test
    void debeCobrarDosHorasDeMotoConNoventaMinutos() {
        // Arrange
        String tipo = "MOTO";
        int minutos = 90;
        boolean frecuente = false;

        // Act
        double resultado = calculadora.calcular(tipo, minutos, frecuente);

        // Assert: 2h × 2.50
        assertEquals(5, resultado);
    }

    @Test
    void debeCobrarTresHorasDeCamion() {
        // Arrange
        String tipo = "CAMION";
        int minutos = 180;
        boolean frecuente = false;

        // Act
        double resultado = calculadora.calcular(tipo, minutos, frecuente);

        // Assert: 3h × 10.00
        assertEquals(30.0, resultado);
    }

    @Test
    void debeRedondearUnMinutoAUnaHora() {
        // Arrange
        int minutos = 1;

        // Act
        double resultado = calculadora.calcular("AUTO", minutos, false);

        // Assert
        assertEquals(5.0, resultado);
    }

    @Test
    void debeRedondearSesentaYUnMinutosADosHoras() {
        // Arrange
        int minutos = 61;

        // Act
        double resultado = calculadora.calcular("AUTO", minutos, false);

        // Assert
        assertEquals(10.0, resultado);
    }

    @Test
    void debeAplicarTopeDiarioDeAuto() {
        // Arrange: 10h × 5 = 50, tope = 40
        int minutos = 600;

        // Act
        double resultado = calculadora.calcular("AUTO", minutos, false);

        // Assert
        assertEquals(40.0, resultado);
    }

    @Test
    void debeAplicarDescuentoAClienteFrecuente() {
        // Arrange: AUTO 2h = 10 → 10% = 9
        int minutos = 120;
        boolean frecuente = true;

        // Act
        double resultado = calculadora.calcular("AUTO", minutos, frecuente);

        // Assert
        assertEquals(9.0, resultado);
    }

    @Test
    void debeRetornarCeroSiLosMinutosSonCero() {
        // Arrange
        int minutos = 0;

        // Act
        double resultado = calculadora.calcular("AUTO", minutos, false);

        // Assert
        assertEquals(0.0, resultado);
    }

    @Test
    void debeLanzarExcepcionSiLosMinutosSonNegativos() {
        // Arrange
        int minutos = -10;

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcular("AUTO", minutos, false));
    }

    @Test
    void debeLanzarExcepcionSiElTipoEsInvalido() {
        // Arrange
        String tipo = "BICICLETA";

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcular(tipo, 60, false));
    }
}
