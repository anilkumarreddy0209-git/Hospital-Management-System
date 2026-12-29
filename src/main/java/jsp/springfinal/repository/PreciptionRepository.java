package jsp.springfinal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jsp.springfinal.entity.Preciption;

public interface PreciptionRepository extends JpaRepository<Preciption, Integer> {
	
	@Query("SELECT p FROM Preciption p WHERE p.medicalRecord.recordId = :recordId")
	Preciption getPreciptionByMedicalRecordId(@Param("recordId") int recordId);
	
	@Query("SELECT p FROM Preciption p WHERE p.medicalRecord.patient.patientName = :patientName")
	List<Preciption> getPreciptionByPatientName(@Param("patientName") String patientName);

}
