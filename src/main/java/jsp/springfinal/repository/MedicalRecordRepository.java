package jsp.springfinal.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jsp.springfinal.entity.MedicalRecord;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Integer>{
	
	@Query("SELECT m FROM MedicalRecord m WHERE m.patient.patientId = :patientId")
	List<MedicalRecord> getMedicalRecordsByPatientId(@Param("patientId") int patientId);
	
	@Query("SELECT m FROM MedicalRecord m WHERE m.doctor.doctorName = :doctorName")
	List<MedicalRecord> getMedicalRecordsByDoctorName(@Param("doctorName") String doctorName);
	
	
	@Query("SELECT m FROM MedicalRecord m WHERE m.visitDate = :visitDate")
	List<MedicalRecord> getMedicalRecordsByVisitDate(@Param("visitDate") LocalDate visitDate);

}
