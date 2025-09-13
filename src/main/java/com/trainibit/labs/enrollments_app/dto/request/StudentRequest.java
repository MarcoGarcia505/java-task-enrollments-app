package com.trainibit.labs.enrollments_app.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class StudentRequest {
    private String name;
    private LocalDate dateOfBirth;
    private String major;
    private double gpa;
}