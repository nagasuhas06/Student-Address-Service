package com.example.student_service.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {

    int studentId;
    String addressLineOne;
    String addressLineTwo;
    String city;
    String state;
    String pincode;
}
