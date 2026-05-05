package com.example.controller;

import com.example.dto.DepartmentAverageDto;
import com.example.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/department-average-gpa")
    public ResponseEntity<List<DepartmentAverageDto>> getDepartmentAverageGpa() {
        List<DepartmentAverageDto> result = studentService.getDepartmentAverageGpa();
        return ResponseEntity.ok(result);
    }
}