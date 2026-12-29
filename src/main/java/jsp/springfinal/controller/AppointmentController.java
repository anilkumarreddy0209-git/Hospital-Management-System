package jsp.springfinal.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import jsp.springfinal.dto.ResponseStructure;
import jsp.springfinal.entity.Appointment;
import jsp.springfinal.entity.AppointmentStatus;
import jsp.springfinal.service.AppointmentService;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public ResponseStructure<Appointment> saveAppointment(@RequestBody Appointment appointment) {

        return appointmentService.saveAppointment(appointment);
    }
    
    //Get all appointments
    @GetMapping
    public ResponseStructure<List<Appointment>> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }
    
    //Get appointment By Id
    @GetMapping("/{id}")
    public ResponseStructure<Appointment> getAppointmentById(@PathVariable int id) {
        return appointmentService.getAppointmentById(id);
    }
    
    //cancel Appointment
    @PutMapping("/cancel/{id}")
    public ResponseStructure<Appointment> cancelAppointment(@PathVariable int id) {
        return appointmentService.cancelAppointment(id);
    }
    
    
    //update Appointment status
    @PutMapping("/status/{id}")
    public ResponseStructure<Appointment> updateAppointmentStatus(
            @PathVariable int id,
            @RequestParam AppointmentStatus status) {

        return appointmentService.updateAppointmentStatus(id, status);
    }
    
    //Get By Appointment Date
    @GetMapping("/date")
    public ResponseStructure<List<Appointment>> getAppointmentsByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate appointmentDate) {

        return appointmentService.getAppointmentsByDate(appointmentDate);
    }
    
    //get appointment By doctor
    @GetMapping("/doctor")
    public ResponseStructure<List<Appointment>> getAppointmentsByDoctorName(
            @RequestParam String doctorName) {

        return appointmentService.getAppointmentsByDoctorName(doctorName);
    }
    
    
    //Get appointment By status
    @GetMapping("/status")
    public ResponseStructure<List<Appointment>> getAppointmentsByStatus(
            @RequestParam AppointmentStatus status) {

        return appointmentService.getAppointmentsByStatus(status);
    }
    
}