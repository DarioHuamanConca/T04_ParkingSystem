package com.parking.system;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//====================
// PRUEBAS UNITARIAS CON PATRON AAA: ARRANGE → ACT → ASSERT
//====================
class RegistroEntradaServiceTest {

    private RegistroEntradaService service;

    @BeforeEach
    void setUp() {
        service = new RegistroEntradaService();
    }

    @Test
    @DisplayName("Debe registrar un vehículo exitosamente cuando los datos son válidos")
    void debeRegistrarVehiculoExitosamente() {
        // Arrange
        String placa = "ABC-123";
        String tipo = "AUTO";
        int hora = 10;
        int minuto = 30;

        // Act
        Vehiculo vehiculo = service.registrarEntrada(placa, tipo, hora, minuto);

        // Assert
        assertNotNull(vehiculo);
        assertEquals("ABC-123", vehiculo.getPlaca());
        assertEquals("AUTO", vehiculo.getTipo());
        assertEquals(10, vehiculo.getHoraEntrada());
        assertEquals(30, vehiculo.getMinutoEntrada());
        assertEquals(1, service.getVehiculosEstacionados().size());
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando la placa es nula o está en blanco")
    void debeLanzarExcepcionSiPlacaEsInvalida() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> service.registrarEntrada(null, "AUTO", 10, 0));
        assertThrows(IllegalArgumentException.class, () -> service.registrarEntrada("   ", "AUTO", 10, 0));
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el tipo de vehículo no está permitido")
    void debeLanzarExcepcionSiTipoDeVehiculoEsInvalido() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> service.registrarEntrada("XYZ-999", "AVION", 10, 0));
        assertThrows(IllegalArgumentException.class, () -> service.registrarEntrada("XYZ-999", "", 10, 0));
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando la hora está fuera de rango (0-23)")
    void debeLanzarExcepcionSiHoraEsInvalida() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> service.registrarEntrada("ABC-123", "AUTO", -1, 30));
        assertThrows(IllegalArgumentException.class, () -> service.registrarEntrada("ABC-123", "AUTO", 24, 30));
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando los minutos están fuera de rango (0-59)")
    void debeLanzarExcepcionSiMinutoEsInvalido() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> service.registrarEntrada("ABC-123", "AUTO", 10, -5));
        assertThrows(IllegalArgumentException.class, () -> service.registrarEntrada("ABC-123", "AUTO", 10, 60));
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando se intenta registrar un vehículo con placa duplicada")
    void debeLanzarExcepcionSiVehiculoYaEstaRegistrado() {
        // Arrange
        service.registrarEntrada("ABC-123", "AUTO", 10, 0);

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> service.registrarEntrada("abc-123", "MOTO", 11, 0));
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando se supera la capacidad máxima de estacionamiento")
    void debeLanzarExcepcionSiEstacionamientoEstaLleno() {
        // Arrange: Llenar 50 espacios
        for (int i = 0; i < 50; i++) {
            service.registrarEntrada("PLA-" + i, "AUTO", 8, 0);
        }

        // Act & Assert: El vehículo 51 debe fallar
        assertThrows(IllegalStateException.class, () -> service.registrarEntrada("EXTRA-999", "AUTO", 9, 0));
    }
}
