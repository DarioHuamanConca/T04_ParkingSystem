package com.parking.system;

import java.util.Scanner;

public class CalculadoraPagoEspageti {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int horas = 0;
        double totalAPagar = 0.0;
        double tarifaBase = 5.0;
        boolean error = false;
        String mensajeError = "";

        try {
            String entrada = scanner.nextLine();
            if (entrada != null) {
                if (!entrada.isEmpty()) {
                    if (entrada.matches("-?\\d+")) {
                        horas = Integer.parseInt(entrada);
                        if (horas > 0) {
                            if (horas == 1) {
                                double temp1 = tarifaBase;
                                double res1 = temp1 * 1;
                                totalAPagar = res1;
                            } else if (horas == 2) {
                                double temp2 = tarifaBase;
                                double res2 = temp2 * 2;
                                totalAPagar = res2;
                            } else if (horas > 2) {
                                double subtotal = 0;
                                for (int i = 0; i < horas; i++) {
                                    subtotal = subtotal + tarifaBase;
                                }
                                totalAPagar = subtotal;
                            }
                        } else if (horas == 0) {
                            error = true;
                            mensajeError = "El número de horas debe ser mayor a cero.";
                        } else if (horas < 0) {
                            error = true;
                            mensajeError = "El número de horas debe ser mayor a cero.";
                        }
                    } else {
                        error = true;
                        mensajeError = "Entrada no válida.";
                    }
                } else {
                    error = true;
                    mensajeError = "Entrada no válida.";
                }
            } else {
                error = true;
                mensajeError = "Entrada no válida.";
            }
        } catch (Exception e) {
            error = true;
            mensajeError = "Entrada no válida.";
        }

        if (error == true) {
            System.err.println("Error: " + mensajeError);
        } else {
            System.out.println("\n---------------------------------");
            System.out.println("Total comisión a pagar: S/ " + totalAPagar);
            System.out.println("---------------------------------");
        }

        scanner.close();
    }
}
