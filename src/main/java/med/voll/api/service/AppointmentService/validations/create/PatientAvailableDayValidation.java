package med.voll.api.service.AppointmentService.validations.create;

import med.voll.api.dto.AppointmentCreateDTO;
import med.voll.api.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class PatientAvailableDayValidation implements AppointmentCreateValidation {
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Override
    public void validate(AppointmentCreateDTO appointment) {
        Long patientId = appointment.patientId();

        LocalDateTime startOfDay = appointment.dateTime().withHour(7);
        LocalDateTime endOfDay = appointment.dateTime().withHour(19);

        boolean hasAppointmentOnSameDay = appointmentRepository.existsByPatientIdAndDateTimeBetween(patientId, startOfDay, endOfDay);

        if (hasAppointmentOnSameDay) {
            throw new IllegalArgumentException("Paciente já possui uma consulta agendada para este dia.");
        }
    }
}
