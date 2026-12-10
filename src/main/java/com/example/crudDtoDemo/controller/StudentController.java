package com.example.crudDtoDemo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crudDtoDemo.dto.CreateRequestDTO;
import com.example.crudDtoDemo.dto.CreateResponseDTO;
import com.example.crudDtoDemo.dto.UpdateRequestDTO;
import com.example.crudDtoDemo.dto.UpdateResponseDTO;
import com.example.crudDtoDemo.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<CreateResponseDTO> createStudent(@Valid @RequestBody CreateRequestDTO studentRequestDTO) {
        CreateResponseDTO studentResp = studentService.createStudent(studentRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(studentResp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateResponseDTO> getStudent(@PathVariable Long id) {
        CreateResponseDTO studentResp = studentService.getStudent(id);
        if (studentResp == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(studentResp);
    }

    @GetMapping
    public ResponseEntity<List<CreateResponseDTO>> getAllStudents() {
        List<CreateResponseDTO> studentResp = studentService.getAllStudents();
        if (studentResp.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(studentResp);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateResponseDTO> updateStudent(@PathVariable Long id,
            @Valid @RequestBody UpdateRequestDTO studentReq) {
        UpdateResponseDTO studentResp = studentService.updateStudent(id, studentReq);
        if (studentResp == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(studentResp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        Boolean isDeleted = studentService.deleteStudent(id);
        if (!isDeleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
        }
        return ResponseEntity.status(HttpStatus.OK).body("Student deleted successfully");
    }

    @PatchMapping("delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoftly(@PathVariable Long id) {
        Boolean isDeleted = studentService.deleteStudentSoftly(id);
        if (!isDeleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
        }
        return ResponseEntity.status(HttpStatus.OK).body("Student deleted successfully");
    }
}
