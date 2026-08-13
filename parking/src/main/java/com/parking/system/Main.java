package com.parking.system;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. PRUEBA DE REGISTRO DE ENTRADA (ESTILO ESPAGUETI) ===");
        CalculadoraTarifaSpaghetti sistema = new CalculadoraTarifaSpaghetti();

        // 1. Registro exitoso
        sistema.registrarEntrada("ABC-123", "AUTO", 10, 30);
        sistema.registrarEntrada("XYZ-999", "MOTO", 11, 15);

        // 2. Intento de registrar la misma placa (Error)
        sistema.registrarEntrada("ABC-123", "CAMION", 12, 0);

        // 3. Intento de registrar con tipo inválido (Error)
        sistema.registrarEntrada("FFF-555", "AVION", 14, 0);

        // 4. Intento de registrar con hora inválida (Error)
        sistema.registrarEntrada("GGG-777", "AUTO", 25, 0);

        System.out.println("\n=== 2. PRUEBA DE CÁLCULO DE PAGO POR HORAS ===");
        CalculadoraPagoService servicio = new CalculadoraPagoService(new BigDecimal("5.00"));
        int horas = 3;
        BigDecimal totalAPagar = servicio.calcularPagoPorHoras(horas);
        System.out.println("Tarifa por hora : S/ " + servicio.getTarifaPorHora());
        System.out.println("Horas registradas: " + horas);
        System.out.println("\n=== 3. PRUEBA DE REGISTRO DE ENTRADA (REFACTORIZADO CON CLEAN CODE) ===");
        RegistroEntradaService servicioRegistro = new RegistroEntradaService();
        Vehiculo v1 = servicioRegistro.registrarEntrada("ABC-123", "AUTO", 10, 30);
        System.out.println("Vehículo registrado correctamente: " + v1.getPlaca() + " [" + v1.getTipo() + "]");
    }
}
