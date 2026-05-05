package com.example.dto;

public class DepartmentAverageDto {
    private String departmentName;
    private Double averageGpa;

    public DepartmentAverageDto(String departmentName, Double averageGpa) {
        this.departmentName = departmentName;
        this.averageGpa = averageGpa;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public Double getAverageGpa() {
        return averageGpa;
    }

    public void setAverageGpa(Double averageGpa) {
        this.averageGpa = averageGpa;
    }
}