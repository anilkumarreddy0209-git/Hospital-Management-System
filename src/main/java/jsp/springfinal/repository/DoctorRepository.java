package jsp.springfinal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jsp.springfinal.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer>{
	
	@Query("SELECT d FROM Doctor d WHERE d.department.departmentId = :departmentId")
	List<Doctor> getDoctorsByDepartmentId(@Param("departmentId") int departmentId);
	
	@Query("SELECT d FROM Doctor d WHERE d.Specialization = :specialization")
	List<Doctor> getDoctorsBySpecialization(@Param("specialization") String specialization);
	
	@Query("SELECT d FROM Doctor d JOIN Appointment a ON a.doctor.doctorId = d.doctorId WHERE a.appointmentId = :appointmentId")
	Doctor getDoctorByAppointmentId(@Param("appointmentId") int appointmentId);
	
	@Query("SELECT DISTINCT a.doctor FROM Appointment a WHERE a.patient.patientId = :patientId")
	List<Doctor> getDoctorsByPatientId(@Param("patientId") int patientId);
}
