package jsp.springfinal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jsp.springfinal.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer>{
	
	@Query("SELECT p FROM Patient p WHERE p.patientName = :name")
	List<Patient> getPatientByName(@Param("name") String name);
	
	@Query("SELECT p FROM Patient p WHERE p.contactNo = :contactNo")
	Patient getPatientByContactNo(@Param("contactNo") Long contactNo);
	
	@Query("SELECT a.patient FROM Appointment a WHERE a.appointmentId = :appointmentId")
	Patient getPatientByAppointmentId(@Param("appointmentId") int appointmentId);
	
	@Query("SELECT m.patient FROM MedicalRecord m WHERE m.recordId = :recordId")
	Patient getPatientByMedicalRecordId(@Param("recordId") int recordId);
	
	@Query("SELECT DISTINCT a.patient FROM Appointment a WHERE a.doctor.doctorId = :doctorId")
	List<Patient> getPatientsByDoctorId(@Param("doctorId") int doctorId);
}
