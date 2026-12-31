package com.tasks.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tasks.DTO.StudentDto;
import com.tasks.Entity.StudentEntity;
import com.tasks.Service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(
            @RequestBody StudentDto dto) {

        try {

            StudentEntity student =
                    studentService.registerStudent(dto);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(student);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(e.getMessage());
        }
    }
}