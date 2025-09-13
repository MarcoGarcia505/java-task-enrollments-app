package com.trainibit.labs.enrollments_app.dao;

import com.trainibit.labs.enrollments_app.dto.response.EnrollmentPageResponse;

public interface EnrollmentDao {
    EnrollmentPageResponse getEnrollments(Integer currentPage, Integer pageSize);
}
