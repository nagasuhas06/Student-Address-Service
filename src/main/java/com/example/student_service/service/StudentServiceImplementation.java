package com.example.student_service.service;

import com.example.student_service.dto.StudentRequest;
import com.example.student_service.entity.Address;
import com.example.student_service.entity.Student;
import com.example.student_service.Feign;
import com.example.student_service.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImplementation implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private Feign newFeign;


    public String saveStudent(StudentRequest studentRequest){
        Student student = new Student();
        student.setStudentName(studentRequest.getStudentName());
        student.setDateOfBirth(studentRequest.getDateOfBirth());
        student.setFatherName(studentRequest.getFatherName());
        student.setPhoneNumber(studentRequest.getPhoneNumber());
        student = studentRepository.save(student);

        Address address = new Address();

        address.setAddressLineOne(studentRequest.getAddressLineOne());
        address.setAddressLineTwo(studentRequest.getAddressLineTwo());
        address.setCity(studentRequest.getCity());
        address.setState(studentRequest.getState());
        address.setPincode(studentRequest.getPincode());
        address.setStudentId(student.getId());
        newFeign.saveAddress(address);

        return "Insertion successful!!!";
    }


    public List<Student> getStudents(){
        return studentRepository.findAll();
    }


    public StudentRequest fetchStudentById(int id) {
        StudentRequest studentRequest = new StudentRequest();
        Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Id Sariyaagi nodle pa"));




        studentRequest.setStudentId(student.getId());
        studentRequest.setStudentName(student.getStudentName());
        studentRequest.setDateOfBirth(student.getDateOfBirth());
        studentRequest.setFatherName(student.getFatherName());
        studentRequest.setPhoneNumber(student.getPhoneNumber());
        Address address = newFeign.getAddress(student.getId());
        studentRequest.setAddressLineOne(address.getAddressLineOne());
        studentRequest.setAddressLineTwo(address.getAddressLineTwo());
        studentRequest.setCity(address.getCity());
        studentRequest.setState(address.getState());
        studentRequest.setPincode(address.getPincode());
        studentRequest.setCity(address.getCity());


        return studentRequest;
    }


}
