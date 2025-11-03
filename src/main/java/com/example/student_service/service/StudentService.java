package com.example.student_service.service;

import com.example.student_service.dto.StudentRequest;
import com.example.student_service.entity.Student;

import java.util.List;

public interface StudentService {

    public String saveStudent(StudentRequest studentRequest);

    public List<Student> getStudents();

    public StudentRequest fetchStudentById(int id);
}
