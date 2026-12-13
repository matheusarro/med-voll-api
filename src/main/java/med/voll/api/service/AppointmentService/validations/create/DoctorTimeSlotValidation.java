package med.voll.api.service.AppointmentService.validations.create;

import med.voll.api.dto.AppointmentCreateDTO;
import med.voll.api.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DoctorTimeSlotValidation implements AppointmentCreateValidation {
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Override
    public void validate(AppointmentCreateDTO appointment) {
        Long doctorId = appointment.doctorId();
        LocalDateTime appointmentDateTime = appointment.dateTime();

        boolean hasAppointmentInTimeSlot = appointmentRepository.existsByDoctorIdAndDateTime(doctorId, appointmentDateTime);

        if (hasAppointmentInTimeSlot) {
            throw new IllegalArgumentException("O médico já possui uma consulta agendada nesse horário.");
        }
    }
}
