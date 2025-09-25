package com.hostitap.management.mapper;


import com.hostitap.management.cofig.ModelMapperConfig;
import com.hostitap.management.dto.DoctorDTO;
import com.hostitap.management.dto.PatientDTO;
import com.hostitap.management.model.Doctor;
import com.hostitap.management.model.Patient;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EntityDtoMapper {

    private final ModelMapper mapper;

    public EntityDtoMapper(ModelMapper mapper) {
        this.mapper = mapper;
    }

    // PatientDTO -> patient(Service will set doctor)
    public Patient toPatientEntity(PatientDTO dto){
        if (dto == null) return null;
        Patient p = mapper.map(dto, Patient.class);
        p.setDoctor(null);
        return p;
    }


    // Patient-> patientDTO including doctorId
    public PatientDTO toPatientDTO(Patient p) {
        if (p == null) return null;
        PatientDTO dto = mapper.map(p, PatientDTO.class);
        if (p.getDoctor() != null)
            dto.setDoctorId(p.getDoctor().getId());
        return dto;
    }


    // DoctorDto --> Doctor(do not map patient here)
    public Doctor toDoctor(DoctorDTO dto){
        if(dto == null) return null;
        Doctor d = mapper.map(dto, Doctor.class);
        d.setPatients(null);
        return d;
    }

    // Doctor --> DoctorDTO(map patients list to patientDTOs)
    public DoctorDTO toDoctorDto(Doctor d) {
        if (d == null) return null;
        DoctorDTO dto = mapper.map(d, DoctorDTO.class);
        List<Patient> patients = d.getPatients();
        if (patients != null) {
         List<PatientDTO> pdto = patients.stream().map(this::toPatientDTO).collect(Collectors.toList());
         dto.setPatient(pdto);
        }
        return dto;

    }

}
