package com.softer.hotel.service;

import com.softer.hotel.model.Habitacion;
import com.softer.hotel.repository.HabitacionRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.MethodName.class)
class HabitacionServiceTest {

    @Mock
    HabitacionRepository habitacionRepository;

    @InjectMocks
    HabitacionService habitacionService;

    @Test
    @DisplayName("Test 1: Debe fallar cuando se ingresa un valor en blanco en cualquier campo")
    void test1_debeFallarCuandoHayCamposEnBlanco() {
        Habitacion habitacion = new Habitacion("", "Carlos Perez", LocalDate.now().plusDays(2));

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> habitacionService.registrarHabitacion(habitacion)
        );

        assertEquals("Debe ingresar los datos requeridos", exception.getMessage());
        verify(habitacionRepository, never()).save(any());
    }

    @Test
    @DisplayName("Test 2: Debe fallar cuando el numero de habitacion no cumple el formato (1, 2 o 3 + 2 digitos)")
    void test2_debeFallarCuandoNumeroHabitacionEsInvalido() {
        Habitacion habitacion = new Habitacion("405", "Carlos Perez", LocalDate.now().plusDays(2));

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> habitacionService.registrarHabitacion(habitacion)
        );

        assertEquals("Ingrese una habitación valida", exception.getMessage());
        verify(habitacionRepository, never()).save(any());
    }
}