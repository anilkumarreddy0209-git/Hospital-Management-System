package jsp.springfinal.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jsp.springfinal.dto.ResponseStructure;
import jsp.springfinal.entity.Patient;
import jsp.springfinal.exception.IdNotFoundException;
import jsp.springfinal.exception.NoRecordFoundException;
import jsp.springfinal.repository.PatientRepository;

@Service
public class PatientService {
	
	@Autowired
	private PatientRepository patientRepository;
	
	public ResponseStructure<List<Patient>> saveAllPatient(List<Patient> patient){
		for (Patient p : patient) {

			if (p.getContactNo() == null || !String.valueOf(p.getContactNo()).matches("[0-9]{10}")) {
			    throw new RuntimeException("Contact number must contain exactly 10 digits");
			}
	    }

		List<Patient> p=patientRepository.saveAll(patient);
		ResponseStructure<List<Patient>> res=new ResponseStructure<List<Patient>>();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Patient Records are inserted successfully");
		res.setData(p);
		return res;
	}
	
	//get All patient Details
	public ResponseStructure<List<Patient>> getAllPatients() {

	    List<Patient> patients = patientRepository.findAll();

	    if (patients.isEmpty()) {
	        throw new NoRecordFoundException("No Patients Found");
	    }

	    ResponseStructure<List<Patient>> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Patients fetched successfully");
	    response.setData(patients);

	    return response;
	}
	
	//Get Patient BY Id
	public ResponseStructure<Patient> getPatientById(int id) {

	    Patient patient = patientRepository.findById(id)
	            .orElseThrow(() -> new IdNotFoundException("Patient ID " + id + " not found"));

	    ResponseStructure<Patient> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Patient fetched successfully");
	    response.setData(patient);

	    return response;
	}
	
	//Update Patient Contact No
	public ResponseStructure<Patient> updatePatientContactNo(int id, Long contactNo) {

	    Patient patient = patientRepository.findById(id)
	            .orElseThrow(() -> new IdNotFoundException("Patient ID " + id + " not found"));

	    patient.setContactNo(contactNo);

	    Patient updatedPatient = patientRepository.save(patient);

	    ResponseStructure<Patient> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Patient contact number updated successfully");
	    response.setData(updatedPatient);

	    return response;
	}
	
	//Delete Patient By Name
	public ResponseStructure<String> deletePatientByName(String name) {

	    List<Patient> patients = patientRepository.getPatientByName(name);

	    if (patients.isEmpty()) {
	        throw new NoRecordFoundException("Patient not found with name: " + name);
	    }

	    if (patients.size() > 1) {
	        throw new IllegalArgumentException("Multiple patients found with this name. Please delete using Patient ID.");
	    }

	    patientRepository.delete(patients.get(0));

	    ResponseStructure<String> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Patient deleted successfully");
	    response.setData("Patient " + name + " deleted successfully");

	    return response;
	}
	
	// Get Patient Details By Contact
	public ResponseStructure<Patient> getPatientByContactNo(Long contactNo) {

	    Patient patient = patientRepository.getPatientByContactNo(contactNo);

	    if (patient == null) {
	        throw new NoRecordFoundException(
	            "Patient not found with contact number: " + contactNo);
	    }

	    ResponseStructure<Patient> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Patient details fetched successfully");
	    response.setData(patient);

	    return response;
	}
	
	//Get Patient Details By Appointment
	public ResponseStructure<Patient> getPatientByAppointmentId(int appointmentId) {

	    Patient patient = patientRepository.getPatientByAppointmentId(appointmentId);

	    if (patient == null) {
	        throw new NoRecordFoundException(
	            "No Patient Found for Appointment ID " + appointmentId);
	    }

	    ResponseStructure<Patient> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Patient details fetched successfully");
	    response.setData(patient);

	    return response;
	}
	
	//Get patient Detaisl By medical Record
	public ResponseStructure<Patient> getPatientByMedicalRecordId(int recordId) {

	    Patient patient = patientRepository.getPatientByMedicalRecordId(recordId);

	    if (patient == null) {
	        throw new NoRecordFoundException(
	                "No Patient Found for Medical Record ID " + recordId);
	    }

	    ResponseStructure<Patient> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Patient details fetched successfully");
	    response.setData(patient);

	    return response;
	}
	
	//patient Details attended by a specific doctor
	public ResponseStructure<List<Patient>> getPatientsByDoctorId(int doctorId) {

	    List<Patient> patients = patientRepository.getPatientsByDoctorId(doctorId);

	    if (patients.isEmpty()) {
	        throw new NoRecordFoundException(
	                "No Patients Found for Doctor ID " + doctorId);
	    }

	    ResponseStructure<List<Patient>> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Patients fetched successfully");
	    response.setData(patients);

	    return response;
	}
	

}

