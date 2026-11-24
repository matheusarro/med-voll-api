package med.voll.api.dto;

import java.time.LocalDateTime;

public record AppointmentDetailDTO(
        Long id,
        Long doctorId,
        Long patientId,
        LocalDateTime dateTime
) {}
