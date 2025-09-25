package com.hostitap.management.service.Impl;


import com.hostitap.management.dto.PatientDTO;
import com.hostitap.management.mapper.EntityDtoMapper;
import com.hostitap.management.model.Doctor;
import com.hostitap.management.model.Patient;
import com.hostitap.management.repository.DoctorRepository;
import com.hostitap.management.repository.PatientRepository;
import com.hostitap.management.service.PatientService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private DoctorRepository doctorRepository;
    @Autowired
    private EntityDtoMapper entityDtoMapper;

    @Override
    public PatientDTO addPatient(PatientDTO patientDTO) {
        Patient p = entityDtoMapper.toPatientEntity(patientDTO);
        Long doctorId = patientDTO.getDoctorId();
        if(doctorId != null){
            Doctor doc = doctorRepository.findById(doctorId).orElseThrow(() -> new RuntimeException("Doctor not found"));
            p.setDoctor(doc);
        }
        Patient saved = patientRepository.save(p);
        return entityDtoMapper.toPatientDTO(saved);
    }

    @Override
    public List<PatientDTO> getALlPatient() {
        return patientRepository.findAll().stream().map(entityDtoMapper::toPatientDTO).collect(Collectors.toList());
    }

    @Override
    public PatientDTO getPatientById(Long id) {
        Patient exit = patientRepository.findById(id).orElseThrow(() -> new RuntimeException("patient not found"));
        return entityDtoMapper.toPatientDTO(exit);
    }

    @Override
    public PatientDTO updatePatient(PatientDTO patientDTO, Long id) {
        return null;
    }

    @Override
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);

    }
}
