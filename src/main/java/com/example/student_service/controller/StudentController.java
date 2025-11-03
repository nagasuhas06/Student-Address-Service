package com.example.student_service.controller;

import com.example.student_service.dto.StudentRequest;
import com.example.student_service.entity.Student;
import com.example.student_service.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/save")
    public String saveDetails(@RequestBody StudentRequest studentRequest) {
        return studentService.saveStudent(studentRequest);
    }

    @GetMapping("/show")
    public List<Student> fetchStudentList() {
        return studentService.getStudents();

    }

    @GetMapping("/welcome")
    public String welcome(){
        return "Welcome to student controller!!!";
    }

    @GetMapping("/show/{id}")
    public StudentRequest fetchStudentById(@PathVariable int id) {
        return studentService.fetchStudentById(id);
    }


}
