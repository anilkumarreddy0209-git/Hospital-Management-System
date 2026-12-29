package jsp.springfinal.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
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
public class Preciption {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer preciptionId;
	private String medicines;
	private String instructions;
	private String dosage;
	
	@OneToOne
	@JoinColumn(name = "medical_record_id", unique = true)
	private MedicalRecord medicalRecord;
}

