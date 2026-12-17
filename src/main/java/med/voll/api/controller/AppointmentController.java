package med.voll.api.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import med.voll.api.dto.AppointmentCreateDTO;
import med.voll.api.dto.AppointmentDeleteDTO;
import med.voll.api.dto.AppointmentDetailDTO;
import med.voll.api.service.AppointmentService.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appointments")
@SecurityRequirement(name = "bearer-key")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    @Transactional
    public ResponseEntity<AppointmentDetailDTO> createAppointment(@RequestBody @Valid AppointmentCreateDTO appointmentData) {
        AppointmentDetailDTO appointment = appointmentService.create(appointmentData);
        return ResponseEntity.ok(appointment);
    }

    @DeleteMapping
    @Transactional
    public ResponseEntity<Void> cancelAppointment(@RequestBody @Valid AppointmentDeleteDTO data) {
        appointmentService.cancel(data);
        return ResponseEntity.noContent().build();
    }
}
