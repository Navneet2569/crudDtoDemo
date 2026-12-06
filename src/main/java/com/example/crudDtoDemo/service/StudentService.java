package com.example.crudDtoDemo.service;

import org.springframework.stereotype.Service;

import com.example.crudDtoDemo.entity.Student;
import com.example.crudDtoDemo.repository.StudentRepository;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student create(Student studentReq) {
        return studentRepository.save(studentReq);
    }
}
