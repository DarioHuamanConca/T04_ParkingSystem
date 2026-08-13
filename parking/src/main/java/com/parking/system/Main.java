package com.parking.system;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Tarifa fija de S/ 5.00 por hora
        CalculadoraPagoService servicio = new CalculadoraPagoService(new BigDecimal("5.00"));
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEMA BANCARIO - COBRO POR HORA DE SERVICIO ===");
        System.out.print("Ingrese la cantidad de horas de uso del servicio: ");
        
        try {
            int horas = scanner.nextInt();
            BigDecimal totalAPagar = servicio.calcularPagoPorHoras(horas);
            
            System.out.println("\n---------------------------------");
            System.out.println("Tarifa por hora : S/ " + servicio.getTarifaPorHora());
            System.out.println("Horas registradas: " + horas);
            System.out.println("Total a pagar    : S/ " + totalAPagar);
            System.out.println("---------------------------------");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error: Entrada no válida.");
        } finally {
            scanner.close();
        }
    }
}
