
package jsp.springfinal.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jsp.springfinal.dto.ResponseStructure;
import jsp.springfinal.entity.MedicalRecord;
import jsp.springfinal.service.MedicalRecordService;

@RestController
@RequestMapping("/medical-records")
public class MedicalRecordController {

    @Autowired
    private MedicalRecordService medicalRecordService;

    @PostMapping
    public ResponseStructure<MedicalRecord> saveMedicalRecord(
            @RequestBody MedicalRecord medicalRecord) {

        return medicalRecordService.saveMedicalRecord(medicalRecord);
    }
    
    //Get all medical Records
    @GetMapping
    public ResponseStructure<List<MedicalRecord>> getAllMedicalRecords() {
        return medicalRecordService.getAllMedicalRecords();
    }
    
    //Get Records By Id
    @GetMapping("/{id}")
    public ResponseStructure<MedicalRecord> getMedicalRecordById(
            @PathVariable int id) {

        return medicalRecordService.getMedicalRecordById(id);
    }
    
    
    //Get Medical Reports BY Patient Id
    @GetMapping("/patient/{patientId}")
    public ResponseStructure<List<MedicalRecord>> getMedicalRecordsByPatientId(
            @PathVariable int patientId) {

        return medicalRecordService.getMedicalRecordsByPatientId(patientId);
    }
    
    
    //Get Medical Records By doctorName
    @GetMapping("/doctor")
    public ResponseStructure<List<MedicalRecord>> getMedicalRecordsByDoctorName(
            @RequestParam
            String doctorName) {

        return medicalRecordService.getMedicalRecordsByDoctorName(doctorName);
    }
    
    //get Medical Records By visit date
    @GetMapping("/date")
    public ResponseStructure<List<MedicalRecord>> getMedicalRecordsByVisitDate(
            @RequestParam("visitDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate visitDate) {

        return medicalRecordService.getMedicalRecordsByVisitDate(visitDate);
    }
    
    
    //Update Diagnosis and treatment
    @PutMapping("/update/{id}")
    public ResponseStructure<MedicalRecord> updateDiagnosisAndTreatment(
            @PathVariable int id,
            @RequestParam String diagnosis,
            @RequestParam String treatment) {

        return medicalRecordService.updateDiagnosisAndTreatment(
                id, diagnosis, treatment);
    }
}
