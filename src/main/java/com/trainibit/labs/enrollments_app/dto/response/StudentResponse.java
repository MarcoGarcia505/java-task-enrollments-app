package com.trainibit.labs.enrollments_app.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class StudentResponse {
    private Integer id;
    private String name;
    private LocalDate dateOfBirth;
    private String major;
    private Double gpa;
}
