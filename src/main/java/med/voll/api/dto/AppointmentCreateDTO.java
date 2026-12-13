package med.voll.api.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record AppointmentCreateDTO(
        Long doctorId,

        @NotNull
        Long patientId,

        @NotNull
        @Future(message = "A consulta deve ser marcada em uma data a partir de hoje.")
        LocalDateTime dateTime,

        SpecialityDTO speciality
) {
}
