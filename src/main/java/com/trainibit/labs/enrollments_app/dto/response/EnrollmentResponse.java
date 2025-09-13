package com.trainibit.labs.enrollments_app.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
public class EnrollmentResponse {
    private Integer studentID;
    private String studentName;
    private String age;
    private Date dateOfBirth;
    private String major;
    private Double gpa;
    private Integer courseID;
    private String courseName;
    private String department;
    private Integer credits;
    private LocalDate enrollmentDate;
}
