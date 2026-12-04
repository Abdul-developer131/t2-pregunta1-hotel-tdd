package com.softer.hotel.model;

import java.time.LocalDate;

public class Habitacion {

    private String numeroHabitacion;
    private String nombreCliente;
    private LocalDate fechaReserva;

    public Habitacion() {
    }

    public Habitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        this.numeroHabitacion = numeroHabitacion;
        this.nombreCliente = nombreCliente;
        this.fechaReserva = fechaReserva;
    }

    public String getNumeroHabitacion() {
        return numeroHabitacion;
    }

    public void setNumeroHabitacion(String numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDate fechaReserva) {
        this.fechaReserva = fechaReserva;
    }
}