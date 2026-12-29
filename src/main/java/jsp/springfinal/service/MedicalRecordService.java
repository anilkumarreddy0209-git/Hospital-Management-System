
package jsp.springfinal.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jsp.springfinal.dto.ResponseStructure;
import jsp.springfinal.entity.MedicalRecord;
import jsp.springfinal.exception.IdNotFoundException;
import jsp.springfinal.exception.NoRecordFoundException;
import jsp.springfinal.repository.MedicalRecordRepository;
import jsp.springfinal.repository.PatientRepository;
import jsp.springfinal.repository.DoctorRepository;

@Service
public class MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    public ResponseStructure<MedicalRecord> saveMedicalRecord(MedicalRecord medicalRecord) {

        if (medicalRecord.getPatient() == null ||
            !patientRepository.existsById(medicalRecord.getPatient().getPatientId())) {
            throw new RuntimeException("Patient ID not found");
        }

        if (medicalRecord.getDoctor() == null ||
            !doctorRepository.existsById(medicalRecord.getDoctor().getDoctorId())) {
            throw new RuntimeException("Doctor ID not found");
        }

        MedicalRecord m = medicalRecordRepository.save(medicalRecord);

        ResponseStructure<MedicalRecord> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.CREATED.value());
        res.setMessage("Medical Record inserted successfully");
        res.setData(m);

        return res;
    }
    
    //Get all medical Records
    public ResponseStructure<List<MedicalRecord>> getAllMedicalRecords() {

        List<MedicalRecord> records = medicalRecordRepository.findAll();

        if (records.isEmpty()) {
            throw new NoRecordFoundException("No Medical Records Found");
        }

        ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Medical Records Fetched Successfully");
        response.setData(records);

        return response;
    }
    
    //Get Records By Id
    public ResponseStructure<MedicalRecord> getMedicalRecordById(int id) {

        MedicalRecord record = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new IdNotFoundException(
                        "Medical Record ID " + id + " not found"));

        ResponseStructure<MedicalRecord> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Medical Record Fetched Successfully");
        response.setData(record);

        return response;
    }
    
    //Get Medical Reports By Patient Id
    public ResponseStructure<List<MedicalRecord>> getMedicalRecordsByPatientId(int patientId) {

        List<MedicalRecord> records =
                medicalRecordRepository.getMedicalRecordsByPatientId(patientId);

        if (records.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Medical Records Found for Patient ID: " + patientId);
        }

        ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Medical Records Fetched Successfully");
        response.setData(records);

        return response;
    }
    
    
    //Get Medical Records By doctor Name
    public ResponseStructure<List<MedicalRecord>> getMedicalRecordsByDoctorName(String doctorName) {

        List<MedicalRecord> records =
                medicalRecordRepository.getMedicalRecordsByDoctorName(doctorName);

        if (records.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Medical Records Found for Doctor: " + doctorName);
        }

        ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Medical Records Fetched Successfully");
        response.setData(records);

        return response;
    }
    
    //Get Medical Records By visit Date
    public ResponseStructure<List<MedicalRecord>> getMedicalRecordsByVisitDate(LocalDate visitDate) {

        List<MedicalRecord> records =
                medicalRecordRepository.getMedicalRecordsByVisitDate(visitDate);

        if (records.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Medical Records Found on: " + visitDate);
        }

        ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Medical Records Fetched Successfully");
        response.setData(records);

        return response;
    }
    
    
    //update Diagnosis and treatment
    public ResponseStructure<MedicalRecord> updateDiagnosisAndTreatment(
            int id, String diagnosis, String treatment) {

        MedicalRecord record = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new IdNotFoundException(
                        "Medical Record ID " + id + " not found"));

        record.setDiagnoisis(diagnosis);
        record.setTreatment(treatment);

        MedicalRecord updatedRecord = medicalRecordRepository.save(record);

        ResponseStructure<MedicalRecord> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Diagnosis and Treatment Updated Successfully");
        response.setData(updatedRecord);

        return response;
    }
}
