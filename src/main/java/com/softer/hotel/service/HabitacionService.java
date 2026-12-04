package com.softer.hotel.service;

import com.softer.hotel.model.Habitacion;
import com.softer.hotel.repository.HabitacionRepository;

import java.time.LocalDate;

public class HabitacionService {

    private final HabitacionRepository habitacionRepository;

    public HabitacionService(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    public String registrarHabitacion(Habitacion habitacion) {
        validarRegistro(habitacion);
        habitacionRepository.save(habitacion);
        return "El registro ha sido exitoso";
    }

    private void validarRegistro(Habitacion habitacion) {
        validarCamposRequeridos(habitacion);
        validarNumeroHabitacion(habitacion.getNumeroHabitacion());
        validarNombreCliente(habitacion.getNombreCliente());
        validarFechaReserva(habitacion.getFechaReserva());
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

    private void validarNombreCliente(String nombreCliente) {
        long letras = nombreCliente.chars().filter(Character::isLetter).count();
        if (letras < 4) {
            throw new IllegalArgumentException(
                    "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres");
        }
    }

    private void validarFechaReserva(LocalDate fechaReserva) {
        if (!fechaReserva.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Debe ingresar una fecha valida");
        }
    }

    private boolean esBlanco(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}