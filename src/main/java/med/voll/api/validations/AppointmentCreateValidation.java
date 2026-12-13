package med.voll.api.validations;

import med.voll.api.dto.AppointmentCreateDTO;

public interface AppointmentCreateValidation {
    void validate(AppointmentCreateDTO appointment);
}
