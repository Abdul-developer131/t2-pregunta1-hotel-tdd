package com.softer.hotel.service;

import com.softer.hotel.model.Habitacion;
import com.softer.hotel.repository.HabitacionRepository;

public class HabitacionService {

    private final HabitacionRepository habitacionRepository;

    public HabitacionService(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    public String registrarHabitacion(Habitacion habitacion) {
        if (habitacion == null
                || habitacion.getNumeroHabitacion() == null || habitacion.getNumeroHabitacion().trim().isEmpty()
                || habitacion.getNombreCliente() == null || habitacion.getNombreCliente().trim().isEmpty()
                || habitacion.getFechaReserva() == null) {
            throw new IllegalArgumentException("Debe ingresar los datos requeridos");
        }
        return null;
    }
}