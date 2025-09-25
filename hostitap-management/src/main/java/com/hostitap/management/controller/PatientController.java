package com.hostitap.management.controller;


import com.hostitap.management.dto.PatientDTO;
import com.hostitap.management.model.Patient;
import com.hostitap.management.service.Impl.PatientServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patient")
public class PatientController {
    
    @Autowired
    private PatientServiceImpl patientServiceImpl;

    @PostMapping
    public PatientDTO createPatient(@RequestBody PatientDTO patientDTO){
        return patientServiceImpl.addPatient(patientDTO);
    }

    @GetMapping
    public List<PatientDTO> getAllPatient(){
        return patientServiceImpl.getALlPatient();
    }

    @GetMapping("/{id}")
    public PatientDTO getPatientById(@PathVariable Long id){
        return patientServiceImpl.getPatientById(id);
    }

    @PutMapping("/{id}")
    public PatientDTO updatePatient(@PathVariable Long id, @RequestBody PatientDTO patientDTO){
        return patientServiceImpl.updatePatient(patientDTO, id);
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id){
         patientServiceImpl.deletePatient(id);
    }
}
