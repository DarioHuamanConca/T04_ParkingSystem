package com.parking.system;

//====================
// CALCULA LA TARIFA DE ESTACIONAMIENTO (VERSION REFACTORIZADA) |
//====================
// * Reglas:
// * - AUTO: S/ 5.00 por hora | tope diario S/ 40.00
// * - MOTO: S/ 2.50 por hora | tope diario S/ 20.00
// * - CAMION: S/ 10.00 por hora | tope diario S/ 80.00
// * - Se cobra por hora o fracción
// * - Cliente frecuente: 10% de descuento
//====================
public class CalculadoraTarifa {

    public double calcular(String tipo, int minutos, boolean frecuente) {
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("El tipo de vehículo es obligatorio");
        }
        if (minutos < 0) {
            throw new IllegalArgumentException("Los minutos no pueden ser negativos");
        }
        if (minutos == 0) {
            return 0.0;
        }

        int horas = (int) Math.ceil(minutos / 60.0);
        double tarifaHora = obtenerTarifaPorHora(tipo);
        double tope = obtenerTopeDiario(tipo);
        double total = Math.min(horas * tarifaHora, tope);

        if (frecuente) {
            total = total * 0.90;
        }
        return total;
    }

    private double obtenerTarifaPorHora(String tipo) {
        return switch (tipo.toUpperCase()) {
            case "AUTO" -> 5.0;
            case "MOTO" -> 2.5;
            case "CAMION" -> 10.0;
            default -> throw new IllegalArgumentException("Tipo de vehículo no válido: " + tipo);
        };
    }

    private double obtenerTopeDiario(String tipo) {
        return switch (tipo.toUpperCase()) {
            case "AUTO" -> 40.0;
            case "MOTO" -> 20.0;
            case "CAMION" -> 80.0;
            default -> throw new IllegalArgumentException("Tipo de vehículo no válido: " + tipo);
        };
    }
}
