package jsp.springfinal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jsp.springfinal.dto.ResponseStructure;
import jsp.springfinal.entity.Patient;
import jsp.springfinal.repository.PatientRepository;
import jsp.springfinal.service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {
	@Autowired
	private PatientRepository patientRepository;
	
	@Autowired
	private PatientService patientService;
	
	@PostMapping("all")
	public ResponseEntity<ResponseStructure<List<Patient>>> saveAllPatient(@RequestBody List<Patient> patient){
		return new ResponseEntity<ResponseStructure<List<Patient>>>(patientService.saveAllPatient(patient),HttpStatus.CREATED);
	}
	
	//get All patient Details
	@GetMapping
	public ResponseStructure<List<Patient>> getAllPatients() {
	    return patientService.getAllPatients();
	}
	
	//Get All patient Details By Id
	@GetMapping("/{id}")
	public ResponseStructure<Patient> getPatientById(@PathVariable int id) {
	    return patientService.getPatientById(id);
	}
	
	//update Patient contact No
	@PutMapping("/{id}/contact")
	public ResponseStructure<Patient> updatePatientContactNo(
	        @PathVariable int id,
	        @RequestParam Long contactNo) {

	    return patientService.updatePatientContactNo(id, contactNo);
	}
	
	//Delete Patient By Name
	@DeleteMapping("/name")
	public ResponseStructure<String> deletePatientByName(@RequestParam String name) {
	    return patientService.deletePatientByName(name);
	}
	
	//Get Patient Details By Contact
	@GetMapping("/contact")
	public ResponseStructure<Patient> getPatientByContactNo(
	        @RequestParam Long contactNo) {

	    return patientService.getPatientByContactNo(contactNo);
	}
	
	//Get Patient Details By Appointment
	@GetMapping("/appointment/{appointmentId}")
	public ResponseStructure<Patient> getPatientByAppointmentId(
	        @PathVariable int appointmentId) {

	    return patientService.getPatientByAppointmentId(appointmentId);
	}
	
	//Get Patient Details By Medical Records
	@GetMapping("/medical-record/{recordId}")
	public ResponseStructure<Patient> getPatientByMedicalRecordId(
	        @PathVariable int recordId) {

	    return patientService.getPatientByMedicalRecordId(recordId);
	}
	
	//Get Patient Details attended by a specific doctor
	@GetMapping("/doctor/{doctorId}")
	public ResponseStructure<List<Patient>> getPatientsByDoctorId(
	        @PathVariable int doctorId) {

	    return patientService.getPatientsByDoctorId(doctorId);
	}
}


