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

    @Test
    @DisplayName("Test 3: Debe fallar cuando el nombre del cliente tiene menos de 4 caracteres alfabeticos")
    void test3_debeFallarCuandoNombreClienteEsCorto() {
        Habitacion habitacion = new Habitacion("101", "Ana", LocalDate.now().plusDays(2));

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> habitacionService.registrarHabitacion(habitacion)
        );

        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                exception.getMessage()
        );
        verify(habitacionRepository, never()).save(any());
    }

    @Test
    @DisplayName("Test 4: Debe fallar cuando la fecha de reserva no es mayor a la fecha actual")
    void test4_debeFallarCuandoFechaReservaNoEsMayorALaActual() {
        Habitacion habitacion = new Habitacion("205", "Carlos Perez", LocalDate.now());

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> habitacionService.registrarHabitacion(habitacion)
        );

        assertEquals("Debe ingresar una fecha valida", exception.getMessage());
        verify(habitacionRepository, never()).save(any());
    }

    @Test
    @DisplayName("Test 5: Debe registrar la habitacion exitosamente cuando todos los datos son validos")
    void test5_debeRegistrarHabitacionExitosamente() {
        Habitacion habitacion = new Habitacion("301", "Carlos Perez", LocalDate.now().plusDays(3));
        when(habitacionRepository.save(habitacion)).thenReturn(habitacion);

        String resultado = habitacionService.registrarHabitacion(habitacion);

        assertEquals("El registro ha sido exitoso", resultado);
        verify(habitacionRepository, times(1)).save(habitacion);
    }
}