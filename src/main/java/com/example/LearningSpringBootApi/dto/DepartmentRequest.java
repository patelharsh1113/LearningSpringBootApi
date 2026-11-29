package com.example.LearningSpringBootApi.dto;

public class DepartmentRequest {

    private String Department;

    public DepartmentRequest(String department) {
        Department = department;
    }

    public String getDepartment() {
        return Department;
    }
}
