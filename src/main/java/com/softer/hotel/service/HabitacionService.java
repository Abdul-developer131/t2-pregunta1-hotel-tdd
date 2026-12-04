package com.softer.hotel.service;

import com.softer.hotel.model.Habitacion;
import com.softer.hotel.repository.HabitacionRepository;

public class HabitacionService {

    private final HabitacionRepository habitacionRepository;

    public HabitacionService(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    public String registrarHabitacion(Habitacion habitacion) {
        validarCamposRequeridos(habitacion);
        validarNumeroHabitacion(habitacion.getNumeroHabitacion());

        long caracteresAlfabeticos = habitacion.getNombreCliente().chars()
                .filter(Character::isLetter)
                .count();
        if (caracteresAlfabeticos < 4) {
            throw new IllegalArgumentException(
                    "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres");
        }

        return null;
    }

    private void validarCamposRequeridos(Habitacion habitacion) {
        if (habitacion == null
                || esBlanco(habitacion.getNumeroHabitacion())
                || esBlanco(habitacion.getNombreCliente())
                || habitacion.getFechaReserva() == null) {
            throw new IllegalArgumentException("Debe ingresar los datos requeridos");
        }
    }

    private void validarNumeroHabitacion(String numeroHabitacion) {
        if (!numeroHabitacion.matches("^[123][0-9]{2}$")) {
            throw new IllegalArgumentException("Ingrese una habitación valida");
        }
    }

    private boolean esBlanco(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}