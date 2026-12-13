package med.voll.api.service.AppointmentService.validations.delete;

import med.voll.api.dto.AppointmentDeleteDTO;
import med.voll.api.entity.AppointmentEntity;
import med.voll.api.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class DeleteLeadTimeValidation implements AppointmentDeleteValidation {
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Override
    public void validate(AppointmentDeleteDTO appointmentData) {
        AppointmentEntity appointment = appointmentRepository.getReferenceById(appointmentData.appointmentId());
        LocalDateTime now = LocalDateTime.now();
        long leadTimeInHours = Duration.between(now, appointment.getDateTime()).toHours();

        if (leadTimeInHours < 24) {
            throw new IllegalArgumentException("Consulta somente pode ser cancelada com antecedência mínima de 24h!");
        }
    }
}
