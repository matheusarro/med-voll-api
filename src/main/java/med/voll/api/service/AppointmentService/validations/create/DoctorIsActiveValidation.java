package med.voll.api.service.AppointmentService.validations.create;

import jakarta.persistence.EntityNotFoundException;
import med.voll.api.dto.AppointmentCreateDTO;
import med.voll.api.entity.DoctorEntity;
import med.voll.api.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DoctorIsActiveValidation implements AppointmentCreateValidation {
    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public void validate (AppointmentCreateDTO appointment) {
        Long doctorId = appointment.doctorId();

        if (doctorId == null) {
            return;
        }

        DoctorEntity doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new EntityNotFoundException("Médico informado não encontrado na base."));

        if (!doctor.isActive()) {
            throw new IllegalStateException("O médico informado não está ativo.");
        }
    }
}
