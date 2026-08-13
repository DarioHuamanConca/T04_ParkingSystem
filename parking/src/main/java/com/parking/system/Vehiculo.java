package com.parking.system;

public class Vehiculo {
    private final String placa;
    private final String tipo;
    private final int horaEntrada;
    private final int minutoEntrada;

    public Vehiculo(String placa, String tipo, int horaEntrada, int minutoEntrada) {
        this.placa = placa;
        this.tipo = tipo;
        this.horaEntrada = horaEntrada;
        this.minutoEntrada = minutoEntrada;
    }

    public String getPlaca() {
        return placa;
    }

    public String getTipo() {
        return tipo;
    }

    public int getHoraEntrada() {
        return horaEntrada;
    }

    public int getMinutoEntrada() {
        return minutoEntrada;
    }
}
