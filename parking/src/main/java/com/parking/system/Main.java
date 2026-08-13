package com.parking.system;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== PRUEBA DE REGISTRO DE ENTRADA (ESTILO ESPAGUETI) ===");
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
    }
}
