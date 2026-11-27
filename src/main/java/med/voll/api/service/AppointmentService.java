package med.voll.api.service;

import med.voll.api.dto.AppointmentCreateDTO;
import med.voll.api.dto.AppointmentDeleteDTO;
import med.voll.api.dto.AppointmentDetailDTO;
import med.voll.api.entity.AppointmentEntity;
import med.voll.api.entity.DoctorEntity;
import med.voll.api.entity.PatientEntity;
import med.voll.api.repository.AppointmentRepository;
import med.voll.api.repository.DoctorRepository;
import med.voll.api.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Transactional
    public AppointmentDetailDTO create(AppointmentCreateDTO appointmentData) {
        if (!patientRepository.existsById(appointmentData.patientId())) {
            throw new IllegalArgumentException("Paciente informado não encontrado na base.");
        }

        if (appointmentData.doctorId() != null && !doctorRepository.existsById(appointmentData.doctorId())) {
            throw new IllegalArgumentException("Médico informado não foi encontrado na base.");
        }

        PatientEntity patientEntity = patientRepository.getReferenceById(appointmentData.patientId());
        DoctorEntity doctorEntity = getDoctorForAppointment(appointmentData);


        AppointmentEntity appointmentEntity = new AppointmentEntity(null, doctorEntity, patientEntity, appointmentData.dateTime(), null);

        appointmentRepository.save(appointmentEntity);
        return new AppointmentDetailDTO(appointmentEntity);
    }

    @Transactional
    public void cancel(AppointmentDeleteDTO data) {
        if (!appointmentRepository.existsById(data.appointmentId())) {
            throw new IllegalArgumentException("Consulta informada não foi encontrada na base.");
        }

        AppointmentEntity appointment = appointmentRepository.getReferenceById(data.appointmentId());
        appointment.cancel(data.reason());
    }

    private DoctorEntity getDoctorForAppointment(AppointmentCreateDTO appointmentData) {
        if (appointmentData.doctorId() != null) {
            return doctorRepository.getReferenceById(appointmentData.doctorId());
        }

        if (appointmentData.speciality() == null) {
            throw new IllegalArgumentException("Especialidade é obrigatória quando médico não for escolhido.");
        }

        return doctorRepository.findRandomDoctorForAppointment(appointmentData.speciality(), appointmentData.dateTime());
    }
}
