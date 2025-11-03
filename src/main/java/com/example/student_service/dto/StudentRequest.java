package com.example.student_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentRequest {

    private String studentName;

    private String dateOfBirth;

    private String fatherName;

    private String phoneNumber;

    private int studentId;

    private String addressLineOne;

    private String addressLineTwo;

    private String city;

    private String state;

    private String pincode;

}
