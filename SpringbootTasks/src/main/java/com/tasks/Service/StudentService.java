package com.tasks.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tasks.DTO.StudentDto;
import com.tasks.Entity.StudentEntity;
import com.tasks.Repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public StudentEntity registerStudent(StudentDto dto) {

        // Check duplicate email

        if (studentRepository.existsByStudentEmail(
                dto.getStudentEmail())) {

            throw new RuntimeException("Email already registered");
        }

        // Convert DTO into Entity

        StudentEntity student = new StudentEntity();

        student.setStudentName(dto.getStudentName());
        student.setStudentAge(dto.getStudentAge());
        student.setStudentEmail(dto.getStudentEmail());
        student.setStudentDepartment(dto.getStudentDepartment());

        // Save student into database

        return studentRepository.save(student);
    }
}