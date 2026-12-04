package com.softer.hotel.service;

import com.softer.hotel.model.Habitacion;
import com.softer.hotel.repository.HabitacionRepository;

public class HabitacionService {

    private final HabitacionRepository habitacionRepository;

    public HabitacionService(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    public String registrarHabitacion(Habitacion habitacion) {
        return null;
    }
}