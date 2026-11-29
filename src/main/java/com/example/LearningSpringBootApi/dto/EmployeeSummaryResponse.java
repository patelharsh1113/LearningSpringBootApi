package com.example.LearningSpringBootApi.dto;

public class EmployeeSummaryResponse {

    private int id;
    private String name;

    public EmployeeSummaryResponse(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
