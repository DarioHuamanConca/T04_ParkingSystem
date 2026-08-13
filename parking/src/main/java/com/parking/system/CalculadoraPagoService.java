package com.parking.system;

import java.math.BigDecimal;

public class CalculadoraPagoService {

    private final BigDecimal tarifaPorHora;

    public CalculadoraPagoService(BigDecimal tarifaPorHora) {
        if (tarifaPorHora == null || tarifaPorHora.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("La tarifa por hora debe ser mayor a 0.");
        }
        this.tarifaPorHora = tarifaPorHora;
    }

    public BigDecimal calcularPagoPorHoras(int horas) {
        if (horas <= 0) {
            throw new IllegalArgumentException("El número de horas debe ser mayor a cero.");
        }

        return tarifaPorHora.multiply(BigDecimal.valueOf(horas));
    }

    public BigDecimal getTarifaPorHora() {
        return tarifaPorHora;
    }
}
