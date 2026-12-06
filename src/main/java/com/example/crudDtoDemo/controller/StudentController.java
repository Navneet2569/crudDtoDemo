package com.example.crudDtoDemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crudDtoDemo.entity.Student;
import com.example.crudDtoDemo.service.StudentService;

@RestController
@RequestMapping("api/students")
public class StudentController {

    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("{id}")
    public ResponseEntity<Student> create(@RequestBody Student student) {
        Student studentResp = studentService.create(student);
        return ResponseEntity.ok(studentResp);
    }

}
