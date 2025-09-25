package com.hostitap.management.dto;


import lombok.Data;

import java.util.List;

@Data
public class DoctorDTO {


    private Long id;
    private String name;
    private String speciality;
    private List<PatientDTO> patient;
}
