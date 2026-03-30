package cibertec;

import java.time.LocalDate;
import java.util.regex.Pattern;

public class ReservationService {

    public String registerReservation(String code, String passenger, String passport, int seats, LocalDate flightDate) {

        // 1. Validar campos vacíos
        if (code == null || code.isEmpty() || passenger == null || passenger.isEmpty() ||
                passport == null || passport.isEmpty() || flightDate == null) {
            return "Debe ingresar todos los datos requeridos";
        }

        // 2. Validar Código de Reserva (3 letras MAYUS + 3 números)
        if (!Pattern.matches("^[A-Z]{3}\\d{3}$", code)) {
            return "Ingrese un código de reserva válido";
        }

        // 3. Validar Nombre (Solo letras, min 5)
        if (!Pattern.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]{5,}$", passenger)) {
            return "El nombre del pasajero debe tener al menos cinco caracteres alfabéticos";
        }

        // 4. Validar Pasaporte (Alfanumérico 8-10)
        if (!Pattern.matches("^[a-zA-Z0-9]{8,10}$", passport)) {
            return "Ingrese un número de pasaporte válido";
        }

        // 5. Validar Asientos (Mayor a 0)
        if (seats <= 0) {
            return "La cantidad de asientos debe ser mayor a cero";
        }

        // 6. Validar Fecha (Posterior a la actual)
        if (!flightDate.isAfter(LocalDate.now())) {
            return "La fecha del vuelo debe ser posterior a la fecha actual";
        }

        return "La reserva ha sido registrada correctamente";
    }
}