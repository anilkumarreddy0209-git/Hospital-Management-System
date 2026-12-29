package jsp.springfinal.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jsp.springfinal.dto.ResponseStructure;
import jsp.springfinal.entity.Appointment;
import jsp.springfinal.entity.AppointmentStatus;
import jsp.springfinal.exception.IdNotFoundException;
import jsp.springfinal.exception.NoRecordFoundException;
import jsp.springfinal.repository.AppointmentRepository;
import jsp.springfinal.repository.DoctorRepository;
import jsp.springfinal.repository.PatientRepository;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    public ResponseStructure<Appointment> saveAppointment(Appointment appointment) {

        if (appointment.getPatient() == null ||
                !patientRepository.existsById(appointment.getPatient().getPatientId())) {

            throw new RuntimeException("Patient ID not found");
        }

        if (appointment.getDoctor() == null ||
                !doctorRepository.existsById(appointment.getDoctor().getDoctorId())) {

            throw new RuntimeException("Doctor ID not found");
        }

        Appointment a = appointmentRepository.save(appointment);

        ResponseStructure<Appointment> res = new ResponseStructure<>();

        res.setStatusCode(HttpStatus.CREATED.value());
        res.setMessage("Appointment inserted successfully");
        res.setData(a);

        return res;
    }
    
    //Get all appointments
    public ResponseStructure<List<Appointment>> getAllAppointments() {

        List<Appointment> appointments = appointmentRepository.findAll();

        if (appointments.isEmpty()) {
            throw new NoRecordFoundException("No Appointments Found");
        }

        ResponseStructure<List<Appointment>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Appointments fetched successfully");
        response.setData(appointments);

        return response;
    }
    
    //Get appointment By Id
    public ResponseStructure<Appointment> getAppointmentById(int id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new IdNotFoundException("Appointment ID " + id + " not found"));

        ResponseStructure<Appointment> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Appointment fetched successfully");
        response.setData(appointment);

        return response;
    }
    
    //Cancel Appointment
    public ResponseStructure<Appointment> cancelAppointment(int id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new IdNotFoundException("Appointment ID " + id + " not found"));

        appointment.setStatus(AppointmentStatus.CANCELLED);

        Appointment updatedAppointment = appointmentRepository.save(appointment);

        ResponseStructure<Appointment> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Appointment cancelled successfully");
        response.setData(updatedAppointment);

        return response;
    }
    
    //update appointment stautus
    public ResponseStructure<Appointment> updateAppointmentStatus(int id, AppointmentStatus status) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new IdNotFoundException("Appointment ID " + id + " not found"));

        appointment.setStatus(status);

        Appointment updatedAppointment = appointmentRepository.save(appointment);

        ResponseStructure<Appointment> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Appointment status updated successfully");
        response.setData(updatedAppointment);

        return response;
    }
    
    //Get appointment Date
    public ResponseStructure<List<Appointment>> getAppointmentsByDate(LocalDate appointmentDate) {

        List<Appointment> appointments = appointmentRepository.getAppointmentsByDate(appointmentDate);

        if (appointments.isEmpty()) {
            throw new NoRecordFoundException("No Appointments Found on " + appointmentDate);
        }

        ResponseStructure<List<Appointment>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Appointments fetched successfully");
        response.setData(appointments);

        return response;
    }
    
    //Get appointment By doctor
    public ResponseStructure<List<Appointment>> getAppointmentsByDoctorName(String doctorName) {

        List<Appointment> appointments =
                appointmentRepository.getAppointmentsByDoctorName(doctorName);

        if (appointments.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Appointments Found for Doctor: " + doctorName);
        }

        ResponseStructure<List<Appointment>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Appointments fetched successfully");
        response.setData(appointments);

        return response;
    }
    
    //Get appointment By status
    public ResponseStructure<List<Appointment>> getAppointmentsByStatus(AppointmentStatus status) {

        List<Appointment> appointments =
                appointmentRepository.getAppointmentsByStatus(status);

        if (appointments.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Appointments Found with status: " + status);
        }

        ResponseStructure<List<Appointment>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Appointments fetched successfully");
        response.setData(appointments);

        return response;
    }
}