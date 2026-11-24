package med.voll.api.dto;

import med.voll.api.entity.AppointmentEntity;

import java.time.LocalDateTime;

public record AppointmentDetailDTO(
        Long id,
        Long doctorId,
        Long patientId,
        LocalDateTime dateTime
) {
    public AppointmentDetailDTO(AppointmentEntity appointment) {
        this(
                appointment.getId(),
                appointment.getDoctor().getId(),
                appointment.getPatient().getId(),
                appointment.getDateTime()
        );
    }
}
