package com.example.crudDtoDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.crudDtoDemo.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}