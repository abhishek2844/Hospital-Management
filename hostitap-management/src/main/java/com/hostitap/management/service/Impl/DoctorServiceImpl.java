package com.hostitap.management.service.Impl;

import com.hostitap.management.dto.DoctorDTO;
import com.hostitap.management.dto.PatientDTO;
import com.hostitap.management.mapper.EntityDtoMapper;
import com.hostitap.management.model.Doctor;
import com.hostitap.management.repository.DoctorRepository;
import com.hostitap.management.repository.PatientRepository;
import com.hostitap.management.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

public class DoctorServiceImpl implements DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;
    @Autowired
    private EntityDtoMapper entityDtoMapper;
    @Autowired
    private PatientRepository patientRepository;

    @Override
    public DoctorDTO addDoctor(DoctorDTO doctorDTO) {

        Doctor d = entityDtoMapper.toDoctor(doctorDTO);
        Doctor saved = doctorRepository.save(d);
        return entityDtoMapper.toDoctorDto(saved);
    }

    @Override
    public List<DoctorDTO> findAllDoctor() {
        return doctorRepository.findAll().stream().map(entityDtoMapper::toDoctorDto).collect(Collectors.toList());
    }

    @Override
    public DoctorDTO getDoctorById(Long id) {
        Doctor exist = doctorRepository.findById(id).orElseThrow(() -> new RuntimeException("doctor not found"));
        return entityDtoMapper.toDoctorDto(exist);
    }

    @Override
    public DoctorDTO updateDoctor(Long id, DoctorDTO doctorDTO) {
        return null;
    }

    @Override
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }
}
