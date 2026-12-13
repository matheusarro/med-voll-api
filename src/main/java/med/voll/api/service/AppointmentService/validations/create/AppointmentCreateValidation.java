package med.voll.api.service.AppointmentService.validations.create;

import med.voll.api.dto.AppointmentCreateDTO;

public interface AppointmentCreateValidation {
    void validate(AppointmentCreateDTO appointment);
}
