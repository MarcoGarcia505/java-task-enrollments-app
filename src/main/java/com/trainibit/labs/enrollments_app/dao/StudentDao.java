package com.trainibit.labs.enrollments_app.dao;

import com.trainibit.labs.enrollments_app.dto.request.StudentRequest;

public interface StudentDao {
    Integer insertStudent(StudentRequest studentRequest);
}
