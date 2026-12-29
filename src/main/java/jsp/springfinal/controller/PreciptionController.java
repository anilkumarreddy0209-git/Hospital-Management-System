
package jsp.springfinal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jsp.springfinal.dto.ResponseStructure;
import jsp.springfinal.entity.Preciption;
import jsp.springfinal.service.PreciptionService;

@RestController
@RequestMapping("/preciptions")
public class PreciptionController {

    @Autowired
    private PreciptionService preciptionService;

    @PostMapping
    public ResponseStructure<Preciption> savePreciption(
            @RequestBody Preciption preciption) {

        return preciptionService.savePreciption(preciption);
    }
    
    //Get all preciptions
    @GetMapping
    public ResponseStructure<List<Preciption>> getAllPreciption() {
        return preciptionService.getAllPreciption();
    }
    
    //Get Preciption By Id
    @GetMapping("/{id}")
    public ResponseStructure<Preciption> getPreciptionById(
            @PathVariable int id) {

        return preciptionService.getPreciptionById(id);
    }
    
    
    //Get preciption By medical Record Id
    @GetMapping("/medical-record/{recordId}")
    public ResponseStructure<Preciption> getPreciptionByMedicalRecordId(
            @PathVariable int recordId) {

        return preciptionService.getPreciptionByMedicalRecordId(recordId);
    }
    
    //Get preciption By patient
    @GetMapping("/patient/name")
    public ResponseStructure<List<Preciption>> getPreciptionByPatientName(
            @RequestParam("patientName") String patientName) {

        return preciptionService.getPreciptionByPatientName(patientName);
    }
}
