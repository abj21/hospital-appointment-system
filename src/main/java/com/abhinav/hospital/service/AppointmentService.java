package com.abhinav.hospital.service;

import com.abhinav.hospital.entity.*;
import com.abhinav.hospital.exception.DuplicateBookingException;
import com.abhinav.hospital.exception.ResourceNotFoundException;
import com.abhinav.hospital.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    public AppointmentService(AppointmentRepository appointmentRepository, PatientRepository patientRepository, DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository; this.patientRepository = patientRepository; this.doctorRepository = doctorRepository;
    }
    @Transactional
    public Appointment book(Long patientId, Long doctorId, Appointment request) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + patientId));
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + doctorId));
        if (appointmentRepository.existsByDoctor_IdAndAppointmentDateAndAppointmentTimeAndStatus(doctorId, request.getAppointmentDate(), request.getAppointmentTime(), AppointmentStatus.BOOKED))
            throw new DuplicateBookingException("Doctor already has an appointment at this date and time");
        request.setPatient(patient); request.setDoctor(doctor); request.setStatus(AppointmentStatus.BOOKED);
        return appointmentRepository.save(request);
    }
    public List<Appointment> findAll() { return appointmentRepository.findAll(); }
    public Appointment findById(Long id) { return appointmentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + id)); }
    public List<Appointment> findByPatient(Long patientId) {
        if (!patientRepository.existsById(patientId)) throw new ResourceNotFoundException("Patient not found with ID: " + patientId);
        return appointmentRepository.findByPatient_Id(patientId);
    }
    public List<Appointment> findByDoctorAndDate(Long doctorId, LocalDate date) {
        if (!doctorRepository.existsById(doctorId)) throw new ResourceNotFoundException("Doctor not found with ID: " + doctorId);
        return appointmentRepository.findByDoctor_IdAndAppointmentDate(doctorId, date);
    }
    @Transactional
    public Appointment cancel(Long id) { Appointment appointment = findById(id); appointment.setStatus(AppointmentStatus.CANCELLED); return appointmentRepository.save(appointment); }
}
