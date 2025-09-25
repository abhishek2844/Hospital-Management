package com.hostitap.management.dto;


import lombok.Data;

@Data
public class PatientDTO {

    private Long id;
    private String name;
    private String gender;
    private String age;
    private Long doctorId;

}
