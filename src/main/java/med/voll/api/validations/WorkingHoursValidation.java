package med.voll.api.validations;

import med.voll.api.dto.AppointmentCreateDTO;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDateTime;

@Component
public class WorkingHoursValidation implements AppointmentCreateValidation {
    public void validate(AppointmentCreateDTO appointment) {
        LocalDateTime appointmentDateTime = appointment.dateTime();
        boolean isSunday = appointmentDateTime.getDayOfWeek().equals(DayOfWeek.SUNDAY);
        boolean isWorkingHours = appointmentDateTime.isAfter(appointmentDateTime.withHour(7).withMinute(0)) &&
                appointmentDateTime.isBefore(appointmentDateTime.withHour(18).withMinute(0));

        if (isSunday || !isWorkingHours) {
            throw new IllegalArgumentException("Consulta fora do horário de funcionamento.");
        }
    }
}
