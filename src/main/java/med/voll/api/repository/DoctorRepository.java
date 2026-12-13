package med.voll.api.repository;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import med.voll.api.dto.SpecialityDTO;
import med.voll.api.entity.DoctorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface DoctorRepository extends JpaRepository<DoctorEntity, Long> {
    @Query("""
                select d from Doctor d
                where d.active = true
                and d.speciality = :speciality
                and d.id not in (
                    select a.doctor.id from Appointment a
                    where a.dateTime = :localDateTime
                )
                order by rand()
                limit 1
            """)
    DoctorEntity findRandomDoctorForAppointment(SpecialityDTO speciality, @NotNull @Future LocalDateTime localDateTime);

    boolean existsBySpeciality(SpecialityDTO speciality);
}
