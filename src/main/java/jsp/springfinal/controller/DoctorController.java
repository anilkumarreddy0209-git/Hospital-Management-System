package jsp.springfinal.controller;

import java.time.DayOfWeek;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jsp.springfinal.dto.ResponseStructure;
import jsp.springfinal.entity.Appointment;
import jsp.springfinal.entity.Doctor;
import jsp.springfinal.repository.DoctorRepository;
import jsp.springfinal.service.AppointmentService;
import jsp.springfinal.service.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	@Autowired
	private DoctorRepository doctorRepository;
	
	@Autowired
	private DoctorService doctorService;
	
	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<Doctor>>> saveAllDoctor(@RequestBody List<Doctor> doctor){
		return new ResponseEntity<ResponseStructure<List<Doctor>>>(doctorService.saveAllDoctor(doctor),HttpStatus.CREATED);
		
	}
	
	//get all doctors details
	@GetMapping
	public ResponseStructure<List<Doctor>> getAllDoctors() {
	    return doctorService.getAllDoctors();
	}
	
	//get doctors By Id
	@GetMapping("/{id}")
	public ResponseStructure<Doctor> getDoctorById(@PathVariable int id) {
	    return doctorService.getDoctorById(id);
	}
	
	//update AvailableDays
	@PutMapping("/{id}/available-days")
	public ResponseStructure<Doctor> updateDoctorAvailableDays(
	        @PathVariable int id,
	        @RequestBody List<DayOfWeek> availableDays) {

	    return doctorService.updateDoctorAvailableDays(id, availableDays);
	}
	
	//get Doctor By Department ID
	
	@GetMapping("/department/{departmentId}")
	public ResponseStructure<List<Doctor>> getDoctorsByDepartmentId(
	        @PathVariable int departmentId) {

	    return doctorService.getDoctorsByDepartmentId(departmentId);
	}
	
	//Get Doctors Details By Specialization
	@GetMapping("/specialization")
	public ResponseStructure<List<Doctor>> getDoctorsBySpecialization(
	        @RequestParam String specialization) {

	    return doctorService.getDoctorsBySpecialization(specialization);
	}
	
	
	//get By Appointment
	@GetMapping("/appointment/{appointmentId}")
	public ResponseStructure<Doctor> getDoctorByAppointmentId(
	        @PathVariable int appointmentId) {

	    return doctorService.getDoctorByAppointmentId(appointmentId);
	}
	
	//get Doctor Details By patient Id
	@GetMapping("/patient/{patientId}")
	public ResponseStructure<List<Doctor>> getDoctorsByPatientId(
	        @PathVariable int patientId) {

	    return doctorService.getDoctorsByPatientId(patientId);
	}
}
