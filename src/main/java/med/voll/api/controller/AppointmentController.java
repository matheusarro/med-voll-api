package med.voll.api.controller;

import jakarta.validation.Valid;
import med.voll.api.dto.AppointmentCreateDTO;
import med.voll.api.dto.AppointmentDetailDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    @PostMapping
    @Transactional
    public ResponseEntity createAppointment(@RequestBody @Valid AppointmentCreateDTO appointment) {
        System.out.println(appointment);
        return ResponseEntity.ok(new AppointmentDetailDTO(null, null, null, null));
    }
}
