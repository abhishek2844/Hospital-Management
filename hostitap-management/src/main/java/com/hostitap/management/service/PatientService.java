package com.hostitap.management.service;

import com.hostitap.management.dto.PatientDTO;

import java.util.List;

public interface PatientService {


     PatientDTO addPatient(PatientDTO patientDTO);
     List<PatientDTO> getALlPatient();
     PatientDTO getPatientById(Long id);
     PatientDTO updatePatient(PatientDTO patientDTO, Long id);
     void deletePatient(Long id);

}
