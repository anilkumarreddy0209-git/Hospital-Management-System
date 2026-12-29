package jsp.springfinal.service;

import java.time.DayOfWeek;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jsp.springfinal.dto.ResponseStructure;
import jsp.springfinal.entity.Appointment;
import jsp.springfinal.entity.Doctor;
import jsp.springfinal.exception.IdNotFoundException;
import jsp.springfinal.exception.NoRecordFoundException;
import jsp.springfinal.repository.DoctorRepository;

@Service
public class DoctorService {
	
	@Autowired
	private DoctorRepository doctorRepository;
	
	
	public ResponseStructure<List<Doctor>> saveAllDoctor(List<Doctor> doctor){
		
		List<Doctor> d=doctorRepository.saveAll(doctor);
		ResponseStructure<List<Doctor>> res=new ResponseStructure<List<Doctor>>();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Doctor Records are successfully inserted");
		res.setData(d);
		return res;
	}
	
	//get all doctors details
	public ResponseStructure<List<Doctor>> getAllDoctors() {

	    List<Doctor> doctors = doctorRepository.findAll();

	    if (doctors.isEmpty()) {
	        throw new NoRecordFoundException("No Doctors Found");
	    }

	    ResponseStructure<List<Doctor>> response = new ResponseStructure<>();

	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Doctors fetched successfully");
	    response.setData(doctors);

	    return response;
	}
	
	
	//get Doctors By Id
	public ResponseStructure<Doctor> getDoctorById(int id) {

	    Doctor doctor = doctorRepository.findById(id)
	            .orElseThrow(() -> new IdNotFoundException("Doctor ID " + id + " not found"));

	    ResponseStructure<Doctor> response = new ResponseStructure<>();

	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Doctor fetched successfully");
	    response.setData(doctor);

	    return response;
	}
	
	//update AvailableDays
	public ResponseStructure<Doctor> updateDoctorAvailableDays(int id, List<DayOfWeek> availableDays) {

	    Doctor doctor = doctorRepository.findById(id)
	            .orElseThrow(() -> new IdNotFoundException("Doctor ID " + id + " not found"));

	    doctor.setAvailableDays(availableDays);

	    Doctor updatedDoctor = doctorRepository.save(doctor);

	    ResponseStructure<Doctor> response = new ResponseStructure<>();

	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Doctor available days updated successfully");
	    response.setData(updatedDoctor);

	    return response;
	}
	
	//getDoctor By Department Id
	public ResponseStructure<List<Doctor>> getDoctorsByDepartmentId(int departmentId) {

	    List<Doctor> doctors = doctorRepository.getDoctorsByDepartmentId(departmentId);

	    if (doctors.isEmpty()) {
	        throw new NoRecordFoundException("No Doctors Found in Department ID " + departmentId);
	    }

	    ResponseStructure<List<Doctor>> response = new ResponseStructure<>();

	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Doctors fetched successfully");
	    response.setData(doctors);

	    return response;
	}
	
	//get Doctors details by Specialization
	public ResponseStructure<List<Doctor>> getDoctorsBySpecialization(String specialization) {

	    List<Doctor> doctors = doctorRepository.getDoctorsBySpecialization(specialization);

	    if (doctors.isEmpty()) {
	        throw new NoRecordFoundException("No Doctors Found with Specialization " + specialization);
	    }

	    ResponseStructure<List<Doctor>> response = new ResponseStructure<>();

	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Doctors fetched successfully");
	    response.setData(doctors);

	    return response;
	}
	
	//Get Doctor Details By Appointment ID
	public ResponseStructure<Doctor> getDoctorByAppointmentId(int appointmentId) {

	    Doctor doctor = doctorRepository.getDoctorByAppointmentId(appointmentId);

	    if (doctor == null) {
	        throw new NoRecordFoundException(
	            "No Doctor Found for Appointment ID " + appointmentId);
	    }

	    ResponseStructure<Doctor> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Doctor details fetched successfully");
	    response.setData(doctor);

	    return response;
	}
	
	//get Doctor Details BY patient ID
	public ResponseStructure<List<Doctor>> getDoctorsByPatientId(int patientId) {

	    List<Doctor> doctors = doctorRepository.getDoctorsByPatientId(patientId);

	    if (doctors.isEmpty()) {
	        throw new NoRecordFoundException(
	            "No Doctors Found for Patient ID " + patientId);
	    }

	    ResponseStructure<List<Doctor>> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Doctor details fetched successfully");
	    response.setData(doctors);

	    return response;
	}
	
}
