package med.voll.api.controller;

import jakarta.validation.Valid;
import med.voll.api.dto.AppointmentCreateDTO;
import med.voll.api.dto.AppointmentDeleteDTO;
import med.voll.api.dto.AppointmentDetailDTO;
import med.voll.api.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    @Transactional
    public ResponseEntity<AppointmentDetailDTO> createAppointment(@RequestBody @Valid AppointmentCreateDTO appointmentData) {
        AppointmentDetailDTO appointment = appointmentService.create(appointmentData);
        return ResponseEntity.ok(new AppointmentDetailDTO(null, null, null, null));
    }

    @DeleteMapping
    @Transactional
    public ResponseEntity<Void> cancelAppointment(@RequestBody @Valid AppointmentDeleteDTO data) {
        appointmentService.cancel(data);
        return ResponseEntity.noContent().build();
    }
}
