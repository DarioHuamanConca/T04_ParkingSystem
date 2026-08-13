package com.parking.system;

//====================
// VERSIÓN ESPAGUETI |
//====================
public class CalculadoraTarifaSpaghetti {

    // Arreglos globales en la misma clase para almacenar datos (estilo espagueti / vectores paralelos)
    public String[] placas = new String[50];
    public String[] tiposVehiculo = new String[50];
    public int[] horasEntrada = new int[50];
    public int[] minutosEntrada = new int[50];
    public boolean[] espaciosOcupados = new boolean[50];
    public int totalVehiculos = 0;

    //====================
    // REGISTRAR ENTRADA (ESTILO ESPAGUETI) |
    //====================
    public boolean registrarEntrada(String placa, String tipo, int hora, int minuto) {
        if (placa != null) {
            if (!placa.equals("")) {
                if (tipo != null) {
                    if (tipo.equals("AUTO") || tipo.equals("auto") || tipo.equals("Auto") ||
                        tipo.equals("MOTO") || tipo.equals("moto") || tipo.equals("Moto") ||
                        tipo.equals("CAMION") || tipo.equals("camion") || tipo.equals("Camion")) {

                        if (hora >= 0 && hora < 24) {
                            if (minuto >= 0 && minuto < 60) {

                                if (totalVehiculos < 50) {
                                    boolean yaExiste = false;
                                    for (int i = 0; i < 50; i++) {
                                        if (espaciosOcupados[i] == true) {
                                            if (placas[i].equals(placa)) {
                                                yaExiste = true;
                                            }
                                        }
                                    }

                                    if (yaExiste == false) {
                                        for (int i = 0; i < 50; i++) {
                                            if (espaciosOcupados[i] == false) {
                                                placas[i] = placa;
                                                tiposVehiculo[i] = tipo;
                                                horasEntrada[i] = hora;
                                                minutosEntrada[i] = minuto;
                                                espaciosOcupados[i] = true;
                                                totalVehiculos = totalVehiculos + 1;
                                                System.out.println("Vehículo registrado: " + placa + " [" + tipo + "] a las " + hora + ":" + minuto + " en espacio " + i);
                                                return true;
                                            }
                                        }
                                    } else {
                                        System.out.println("Error: El vehículo con placa " + placa + " ya está estacionado.");
                                        return false;
                                    }
                                } else {
                                    System.out.println("Error: El estacionamiento está completamente lleno.");
                                    return false;
                                }

                            } else {
                                System.out.println("Error: Minutos inválidos (" + minuto + "). Debe ser entre 0 y 59.");
                                return false;
                            }
                        } else {
                            System.out.println("Error: Hora inválida (" + hora + "). Debe ser entre 0 y 23.");
                            return false;
                        }

                    } else {
                        System.out.println("Error: Tipo de vehículo no válido (" + tipo + "). Usar AUTO, MOTO o CAMION.");
                        return false;
                    }
                } else {
                    System.out.println("Error: El tipo de vehículo no puede ser nulo.");
                    return false;
                }
            } else {
                System.out.println("Error: La placa no puede estar vacía.");
                return false;
            }
        } else {
            System.out.println("Error: La placa no puede ser nula.");
            return false;
        }
        return false;
    }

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
