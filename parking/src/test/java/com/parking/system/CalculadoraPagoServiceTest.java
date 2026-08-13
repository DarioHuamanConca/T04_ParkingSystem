package com.parking.system;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraPagoServiceTest {

    private CalculadoraPagoService calculadora;

    @BeforeEach
    void setUp() {
        // Tarifa base de 5.00 para los tests
        calculadora = new CalculadoraPagoService(new BigDecimal("5.00"));
    }

    @Test
    @DisplayName("Debe calcular correctamente el pago para 3 horas de estacionamiento")
    void calcularPagoPorHoras_Exitoso() {
        // 1. ARRANGE (Preparar datos)
        int horasEstacionado = 3;
        BigDecimal valorEsperado = new BigDecimal("15.00");

        // 2. ACT (Ejecutar el método a probar)
        BigDecimal resultado = calculadora.calcularPagoPorHoras(horasEstacionado);

        // 3. ASSERT (Verificar resultados)
        assertEquals(valorEsperado, resultado, "El monto calculado debe coincidir exactamente con el esperado");
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el número de horas es 0 o negativo")
    void calcularPagoPorHoras_HorasInvalidas_LanzaExcepcion() {
        // 1. ARRANGE
        int horasInvalidas = 0;

        // 2. ACT & 3. ASSERT
        assertThrows(IllegalArgumentException.class, () -> {
            calculadora.calcularPagoPorHoras(horasInvalidas);
        }, "Debe lanzar una excepción al ingresar horas inválidas");
    }

    @Test
    @DisplayName("Debe lanzar excepción al inicializar con tarifa nula o <= 0")
    void constructor_TarifaInvalida_LanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new CalculadoraPagoService(null));
        assertThrows(IllegalArgumentException.class, () -> new CalculadoraPagoService(BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class, () -> new CalculadoraPagoService(new BigDecimal("-5.00")));
    }
}
