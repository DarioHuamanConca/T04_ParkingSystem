package com.parking.system;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

//====================
// REGISTRO DE ENTRADA (VERSION REFACTORIZADA) |
//====================
public class RegistroEntradaService {

    private static final int CAPACIDAD_MAXIMA = 50;
    private static final Set<String> TIPOS_PERMITIDOS = Set.of("AUTO", "MOTO", "CAMION");
    private final List<Vehiculo> vehiculosEstacionados = new ArrayList<>();

    public Vehiculo registrarEntrada(String placa, String tipo, int hora, int minuto) {
        validarPlaca(placa);
        validarTipoVehiculo(tipo);
        validarHorario(hora, minuto);
        validarCapacidad();
        validarDisponibilidadPlaca(placa);

        Vehiculo nuevoVehiculo = new Vehiculo(placa.toUpperCase().trim(), tipo.toUpperCase().trim(), hora, minuto);
        vehiculosEstacionados.add(nuevoVehiculo);
        return nuevoVehiculo;
    }

    private void validarPlaca(String placa) {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("La placa del vehículo es obligatoria");
        }
    }

    private void validarTipoVehiculo(String tipo) {
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("El tipo de vehículo es obligatorio");
        }
        if (!TIPOS_PERMITIDOS.contains(tipo.toUpperCase().trim())) {
            throw new IllegalArgumentException("Tipo de vehículo no permitido: " + tipo);
        }
    }

    private void validarHorario(int hora, int minuto) {
        if (hora < 0 || hora > 23) {
            throw new IllegalArgumentException("La hora debe estar entre 0 y 23");
        }
        if (minuto < 0 || minuto > 59) {
            throw new IllegalArgumentException("Los minutos deben estar entre 0 y 59");
        }
    }

    private void validarCapacidad() {
        if (vehiculosEstacionados.size() >= CAPACIDAD_MAXIMA) {
            throw new IllegalStateException("El estacionamiento ha alcanzado su capacidad máxima (" + CAPACIDAD_MAXIMA + ")");
        }
    }

    private void validarDisponibilidadPlaca(String placa) {
        boolean yaExiste = vehiculosEstacionados.stream()
                .anyMatch(v -> v.getPlaca().equalsIgnoreCase(placa.trim()));
        if (yaExiste) {
            throw new IllegalStateException("El vehículo con placa " + placa + " ya se encuentra registrado");
        }
    }

    public List<Vehiculo> getVehiculosEstacionados() {
        return List.copyOf(vehiculosEstacionados);
    }
}
