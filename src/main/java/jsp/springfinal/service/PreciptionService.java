
package jsp.springfinal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jsp.springfinal.dto.ResponseStructure;
import jsp.springfinal.entity.Preciption;
import jsp.springfinal.exception.IdNotFoundException;
import jsp.springfinal.exception.NoRecordFoundException;
import jsp.springfinal.repository.PreciptionRepository;
import jsp.springfinal.repository.MedicalRecordRepository;

@Service
public class PreciptionService {

    @Autowired
    private PreciptionRepository preciptionRepository;

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    public ResponseStructure<Preciption> savePreciption(Preciption preciption) {

        if (preciption.getMedicalRecord() == null ||
            !medicalRecordRepository.existsById(
                preciption.getMedicalRecord().getRecordId())) {

            throw new RuntimeException("Medical Record ID not found");
        }

        Preciption p = preciptionRepository.save(preciption);

        ResponseStructure<Preciption> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.CREATED.value());
        res.setMessage("Prescription inserted successfully");
        res.setData(p);

        return res;
    }
    
    //Get all preciptions
    public ResponseStructure<List<Preciption>> getAllPreciption() {

        List<Preciption> preciptionList = preciptionRepository.findAll();

        if (preciptionList.isEmpty()) {
            throw new NoRecordFoundException("No Prescriptions Found");
        }

        ResponseStructure<List<Preciption>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Prescriptions Fetched Successfully");
        response.setData(preciptionList);

        return response;
    }
    
    
    //Get preciption BY Id
    public ResponseStructure<Preciption> getPreciptionById(int id) {

        Preciption preciption = preciptionRepository.findById(id)
                .orElseThrow(() -> new IdNotFoundException(
                        "Prescription ID " + id + " not found"));

        ResponseStructure<Preciption> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Prescription Fetched Successfully");
        response.setData(preciption);

        return response;
    }
    
    
    //Get Preciption By Medical Record Id
    public ResponseStructure<Preciption> getPreciptionByMedicalRecordId(int recordId) {

        Preciption preciption =
                preciptionRepository.getPreciptionByMedicalRecordId(recordId);

        if (preciption == null) {
            throw new NoRecordFoundException(
                    "No Prescription Found for Medical Record ID: " + recordId);
        }

        ResponseStructure<Preciption> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Prescription Fetched Successfully");
        response.setData(preciption);

        return response;
    }
    
    //Get Preciption By patient
    public ResponseStructure<List<Preciption>> getPreciptionByPatientName(String patientName) {

        List<Preciption> preciptionList =
                preciptionRepository.getPreciptionByPatientName(patientName);

        if (preciptionList.isEmpty()) {
            throw new NoRecordFoundException(
                    "No Prescriptions Found for Patient: " + patientName);
        }

        ResponseStructure<List<Preciption>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Prescriptions Fetched Successfully");
        response.setData(preciptionList);

        return response;
    }
}
