package com.trainibit.labs.enrollments_app.controller;


import com.trainibit.labs.enrollments_app.dto.response.EnrollmentPageResponse;
import com.trainibit.labs.enrollments_app.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @GetMapping()
    public ResponseEntity<EnrollmentPageResponse> getEnrollment(@RequestParam int page, @RequestParam int size) {
        try {
            return ResponseEntity.ok(enrollmentService.getEnrollments(page, size));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
