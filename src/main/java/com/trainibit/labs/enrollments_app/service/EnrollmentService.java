package com.trainibit.labs.enrollments_app.service;

import com.trainibit.labs.enrollments_app.dto.response.EnrollmentPageResponse;

public interface EnrollmentService {
    EnrollmentPageResponse getEnrollments(int currentPage, int pageSize);
}
