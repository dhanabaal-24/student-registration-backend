package com.ciel.studentportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ciel.studentportal.entity.Student;
import com.ciel.studentportal.repository.StudentRepository;

@RestController
@RequestMapping("/api/students")
@CrossOrigin("*")
public class StudentController {

    @Autowired
    private StudentRepository repository;

    @PostMapping
    public Student saveStudent(@RequestBody Student student) {

        System.out.println("First Name = " + student.getFirstName());
        System.out.println("Last Name = " + student.getLastName());
        System.out.println("Gender = " + student.getGender());
        System.out.println("DOB = " + student.getDob());
        System.out.println("Mobile = " + student.getMobile());
        System.out.println("Email = " + student.getEmail());
        System.out.println("Address = " + student.getAddress());

        return repository.save(student);
    }
}