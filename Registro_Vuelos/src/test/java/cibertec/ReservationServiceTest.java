package cibertec;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class ReservationServiceTest {

    private ReservationService service;

    @BeforeEach
    void setUp() {
        service = new ReservationService();
    }

    @Test
    @DisplayName("Debe registrar correctamente con datos válidos")
    void testValidReservation() {
        String result = service.registerReservation("ABC123", "Juan Perez", "A12345678", 2, LocalDate.now().plusDays(1));
        assertEquals("La reserva ha sido registrada correctamente", result);
    }

    @Test
    @DisplayName("Debe fallar si el código de reserva es inválido")
    void testInvalidCode() {
        // Caso: minúsculas o menos caracteres
        String result = service.registerReservation("abc12", "Juan Perez", "A12345678", 2, LocalDate.now().plusDays(1));
        assertEquals("Ingrese un código de reserva válido", result);
    }

    @Test
    @DisplayName("Debe fallar si el nombre es muy corto o tiene números")
    void testInvalidName() {
        String result = service.registerReservation("ABC123", "Jua1", "A12345678", 2, LocalDate.now().plusDays(1));
        assertEquals("El nombre del pasajero debe tener al menos cinco caracteres alfabéticos", result);
    }

    @Test
    @DisplayName("Debe fallar si el pasaporte no cumple el rango 8-10")
    void testInvalidPassport() {
        String result = service.registerReservation("ABC123", "Juan Perez", "PASS1", 2, LocalDate.now().plusDays(1));
        assertEquals("Ingrese un número de pasaporte válido", result);
    }

    @Test
    @DisplayName("Debe fallar si los asientos son 0 o negativos")
    void testInvalidSeats() {
        String result = service.registerReservation("ABC123", "Juan Perez", "A12345678", 0, LocalDate.now().plusDays(1));
        assertEquals("La cantidad de asientos debe ser mayor a cero", result);
    }

    @Test
    @DisplayName("Debe fallar si la fecha es hoy o pasada")
    void testInvalidDate() {
        String result = service.registerReservation("ABC123", "Juan Perez", "A12345678", 2, LocalDate.now());
        assertEquals("La fecha del vuelo debe ser posterior a la fecha actual", result);
    }

    @Test
    @DisplayName("Debe fallar si hay campos vacíos")
    void testEmptyFields() {
        String result = service.registerReservation("", "Juan Perez", "A12345678", 2, LocalDate.now().plusDays(1));
        assertEquals("Debe ingresar todos los datos requeridos", result);
    }
}