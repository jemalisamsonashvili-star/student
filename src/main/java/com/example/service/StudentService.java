package com.example.service;

import com.example.dto.DepartmentAverageDto;
import com.example.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional(readOnly = true)
    public List<DepartmentAverageDto> getDepartmentAverageGpa() {
        return studentRepository.findDepartmentAverageGpa();
    }
}