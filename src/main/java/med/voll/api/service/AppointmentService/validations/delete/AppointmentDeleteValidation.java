package med.voll.api.service.AppointmentService.validations.delete;

import med.voll.api.dto.AppointmentDeleteDTO;

public interface AppointmentDeleteValidation {
    void validate(AppointmentDeleteDTO appointment);
}
