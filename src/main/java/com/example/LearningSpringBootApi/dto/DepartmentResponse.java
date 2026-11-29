package com.example.LearningSpringBootApi.dto;

import com.example.LearningSpringBootApi.model.Employee;

import java.util.List;

public class DepartmentResponse {

    private int id;
    private String department;
    private List<EmployeeSummaryResponse> employees;

    public DepartmentResponse(String department, int id, List<EmployeeSummaryResponse> employees ) {
        this.department = department;
        this.id = id;
        this.employees = employees;
    }

    public int getId() {
        return id;
    }

    public String getDepartment() {
        return department;
    }

    public List<EmployeeSummaryResponse> getEmployees() {
        return employees;
    }
}
