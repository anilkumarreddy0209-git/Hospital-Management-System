package jsp.springfinal.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MedicalRecord {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer recordId;
	private String diagnoisis;
	private String treatment;
	private LocalDate visitDate;
	
	@JoinColumn(name="patient_id")
	@ManyToOne
	private Patient patient;
	
	@JoinColumn(name="doctor_id")
	@ManyToOne
	private Doctor doctor;
	
	
	@OneToOne(mappedBy = "medicalRecord")
	@JsonIgnore
	private Preciption preciption;
	
}
