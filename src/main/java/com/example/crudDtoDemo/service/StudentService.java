package com.example.crudDtoDemo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.crudDtoDemo.dto.CreateRequestDTO;
import com.example.crudDtoDemo.dto.CreateResponseDTO;
import com.example.crudDtoDemo.dto.UpdateRequestDTO;
import com.example.crudDtoDemo.dto.UpdateResponseDTO;
import com.example.crudDtoDemo.entity.Student;
import com.example.crudDtoDemo.exception.DuplicateResourceException;
import com.example.crudDtoDemo.exception.ResourceNotFoundException;
import com.example.crudDtoDemo.repository.StudentRepository;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public CreateResponseDTO createStudent(CreateRequestDTO studentRequestDTO) {
        Student student = mapToCreateEntity(studentRequestDTO);
        if (emailExists(student)) {
            throw new DuplicateResourceException("Student with email " + student.getEmail() + " already exists");
        }
        Student studentResp = studentRepository.save(student);
        return mapToCreateDTO(studentResp);
    }

    public CreateResponseDTO getStudent(Long id) {
        Student studentResp = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " not found"));
        return mapToCreateDTO(studentResp);
    }

    public List<CreateResponseDTO> getAllStudents() {
        List<Student> studentResp = studentRepository.findByDeletedIsFalse();

        return studentResp.stream().map(this::mapToCreateDTO).toList();
    }

    public UpdateResponseDTO updateStudent(Long id, UpdateRequestDTO studentReq) {
        Student existingStudent = studentRepository.findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " not found"));

        existingStudent.setName(studentReq.getName());
        existingStudent.setRollNo(studentReq.getRollNo());
        existingStudent.setSubject(studentReq.getSubject());
        existingStudent.setAge(studentReq.getAge());
        existingStudent.setUpdatedAt(LocalDateTime.now());

        Student studentResp = studentRepository.save(existingStudent);

        return mapToUpdateDTO(studentResp);
    }

    public void deleteStudent(Long id) {
        Student studentToDelete = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " not found"));
        studentRepository.delete(studentToDelete);
    }

    public Boolean deleteStudentSoftly(Long id) {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if (existingStudent.isEmpty()) {
            return false;
        }
        Student studentToSave = existingStudent.get();
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);
        return true;
    }

    private Student mapToCreateEntity(CreateRequestDTO studentRequestDTO) {
        Student student = new Student();
        student.setName(studentRequestDTO.getName());
        student.setRollNo(studentRequestDTO.getRollNo());
        student.setSubject(studentRequestDTO.getSubject());
        student.setEmail(studentRequestDTO.getEmail());
        student.setAge(studentRequestDTO.getAge());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        student.setDeleted(false);
        return student;
    }

    private CreateResponseDTO mapToCreateDTO(Student student) {
        CreateResponseDTO responseDTO = new CreateResponseDTO();
        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setRollNo(student.getRollNo());
        responseDTO.setSubject(student.getSubject());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setAge(student.getAge());
        responseDTO.setCreatedAt(student.getCreatedAt());
        responseDTO.setUpdatedAt(student.getUpdatedAt());
        responseDTO.setMessage("Student created successfully");
        return responseDTO;
    }

    private UpdateResponseDTO mapToUpdateDTO(Student student) {
        UpdateResponseDTO responseDTO = new UpdateResponseDTO();
        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setRollNo(student.getRollNo());
        responseDTO.setSubject(student.getSubject());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setAge(student.getAge());
        responseDTO.setCreatedAt(student.getCreatedAt());
        responseDTO.setUpdatedAt(student.getUpdatedAt());
        responseDTO.setMessage("Student updated successfully");
        return responseDTO;
    }

    private Boolean emailExists(Student student) {
        return studentRepository.existsByEmail(student.getEmail());
    }
}
