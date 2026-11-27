package med.voll.api.dto;

import jakarta.validation.constraints.NotNull;

public record AppointmentDeleteDTO(
        @NotNull
        Long appointmentId,

        @NotNull
        AppointmentCancelingReasonDTO reason
) {
}
