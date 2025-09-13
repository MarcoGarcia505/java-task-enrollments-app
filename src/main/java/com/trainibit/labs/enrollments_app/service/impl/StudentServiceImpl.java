package com.trainibit.labs.enrollments_app.service.impl;

import com.trainibit.labs.enrollments_app.dao.StudentDao;
import com.trainibit.labs.enrollments_app.dto.request.StudentRequest;
import com.trainibit.labs.enrollments_app.dto.response.StudentResponse;
import com.trainibit.labs.enrollments_app.service.StudentService;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {


    private final StudentDao studentDao;

    public StudentServiceImpl(StudentDao studentDao) {
        this.studentDao = studentDao;
    }


    @Override
    public StudentResponse insertStudent(StudentRequest studentRequest) {
        StudentResponse studentResponse = new StudentResponse();
        Integer id = studentDao.insertStudent(studentRequest);
        studentResponse.setId(id);
        studentResponse.setDateOfBirth(studentRequest.getDateOfBirth());
        studentResponse.setMajor(studentRequest.getMajor());
        studentResponse.setName(studentRequest.getName());
        studentResponse.setGpa(studentRequest.getGpa());
        return studentResponse;
    }


}