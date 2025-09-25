package com.hostitap.management.service;

import com.hostitap.management.dto.DoctorDTO;

import java.util.List;

public interface DoctorService {

    DoctorDTO addDoctor(DoctorDTO doctorDTO);
    List <DoctorDTO> findAllDoctor();
    DoctorDTO getDoctorById(Long id);
    DoctorDTO updateDoctor(Long id, DoctorDTO doctorDTO);
    void deleteDoctor(Long id);

}
