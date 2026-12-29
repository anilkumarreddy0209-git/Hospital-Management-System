package jsp.springfinal.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jsp.springfinal.entity.Appointment;
import jsp.springfinal.entity.AppointmentStatus;
import jsp.springfinal.entity.Department;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer>{
	
	@Query("SELECT a FROM Appointment a WHERE CAST(a.appointmentDateTime AS date) = :appointmentDate")
	List<Appointment> getAppointmentsByDate(@Param("appointmentDate") LocalDate appointmentDate);
	
	@Query("SELECT a FROM Appointment a WHERE a.doctor.doctorName = :doctorName")
	List<Appointment> getAppointmentsByDoctorName(@Param("doctorName") String doctorName);
	
	
	@Query("SELECT a FROM Appointment a WHERE a.status = :status")
	List<Appointment> getAppointmentsByStatus(
	        @Param("status") AppointmentStatus status);
}
