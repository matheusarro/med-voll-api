package med.voll.api.service.AppointmentService.validations.create;


import jakarta.persistence.EntityNotFoundException;
import med.voll.api.dto.AppointmentCreateDTO;
import med.voll.api.entity.PatientEntity;
import med.voll.api.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PatientIsActiveValidation implements AppointmentCreateValidation {
    @Autowired
    private PatientRepository patientRepository;

    @Override
    public void validate(AppointmentCreateDTO appointment) {
        Long patientId = appointment.patientId();

        if (patientId == null) {
            return;
        }

        PatientEntity patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Paciente informado não encontrado na base."));

        if (!patient.isActive()) {
            throw new IllegalStateException("O paciente informado não está ativo.");
        }
    }
}
