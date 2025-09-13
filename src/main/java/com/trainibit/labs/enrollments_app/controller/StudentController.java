package com.trainibit.labs.enrollments_app.controller;

import com.trainibit.labs.enrollments_app.dto.request.StudentRequest;
import com.trainibit.labs.enrollments_app.dto.response.StudentResponse;
import com.trainibit.labs.enrollments_app.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(@RequestBody StudentRequest student) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(studentService.insertStudent(student));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
