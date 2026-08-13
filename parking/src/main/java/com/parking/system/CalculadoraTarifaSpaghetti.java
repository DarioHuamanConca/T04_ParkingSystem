package com.parking.system;

//====================
// VERSIÓN ESPAGUETI |
//====================
public class CalculadoraTarifaSpaghetti {

    public double calcular(String tipo, int minutos, boolean frecuente) {
        double total = 0;
        if (minutos < 0) {
            return -1;
        }
        if (tipo == null) {
            return -1;
        }
        if (minutos == 0) {
            return 0;
        }

        int horas = minutos / 60;
        if (minutos % 60 != 0) {
            horas = horas + 1;
        }
        if (horas == 0) {
            horas = 1;
        }

        if (tipo.equals("AUTO") || tipo.equals("auto") || tipo.equals("Auto")) {
            total = horas * 5.0;
            if (total > 40) {
                total = 40;
            }
            if (frecuente == true) {
                total = total - (total * 0.10);
            }
        } else {
            if (tipo.equals("MOTO") || tipo.equals("moto") || tipo.equals("Moto")) {
                total = horas * 2.5;
                if (total > 20) {
                    total = 20;
                }
                if (frecuente == true) {
                    total = total - (total * 0.10);
                }
            } else {
                if (tipo.equals("CAMION") || tipo.equals("camion") || tipo.equals("Camion")) {
                    total = horas * 10.0;
                    if (total > 80) {
                        total = 80;
                    }
                    if (frecuente == true) {
                        total = total - (total * 0.10);
                    }
                } else {
                    return -1;
                }
            }
        }
        return total;
    }
}
