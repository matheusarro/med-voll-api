package med.voll.api.repository;

import med.voll.api.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long> {
    boolean existsByDoctorIdAndDateTime(Long doctorId, LocalDateTime appointmentDateTime);

    boolean existsByPatientIdAndDateTimeBetween(Long patientId, LocalDateTime start, LocalDateTime end);
}
