package med.voll.api.validations;

import med.voll.api.dto.AppointmentCreateDTO;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class LeadTimeValidation implements AppointmentCreateValidation {
    public void validate(AppointmentCreateDTO appointment) {
        LocalDateTime appointmentDateTime = appointment.dateTime();
        LocalDateTime now = LocalDateTime.now();
        long leadTimeInMinutes = Duration.between(now, appointmentDateTime).toMinutes();

        if (leadTimeInMinutes < 30) {
            throw new IllegalArgumentException("Consulta deve ser agendada com pelo menos 30 minutos de antecedência.");
        }
    }
}
