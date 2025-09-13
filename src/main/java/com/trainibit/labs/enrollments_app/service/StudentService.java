package com.trainibit.labs.enrollments_app.service;

import com.trainibit.labs.enrollments_app.dto.request.StudentRequest;
import com.trainibit.labs.enrollments_app.dto.response.StudentResponse;

public interface StudentService {
    StudentResponse insertStudent(StudentRequest studentRequest);
}
