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

    private boolean esBlanco(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}