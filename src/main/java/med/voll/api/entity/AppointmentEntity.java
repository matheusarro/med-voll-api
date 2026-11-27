package med.voll.api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.voll.api.dto.AppointmentCancelingReasonDTO;

import java.time.LocalDateTime;

@Table(name="appointments")
@Entity(name="Appointment")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class AppointmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id")
    private DoctorEntity doctor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id")
    private PatientEntity patient;

    private LocalDateTime dateTime;

    @Enumerated(EnumType.STRING)
    private AppointmentCancelingReasonDTO cancelReason;

    public void cancel(@NotNull AppointmentCancelingReasonDTO reason) {
        this.cancelReason = reason;
    }
}
