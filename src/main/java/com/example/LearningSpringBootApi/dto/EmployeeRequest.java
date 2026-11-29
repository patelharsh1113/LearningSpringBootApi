package com.example.LearningSpringBootApi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class EmployeeRequest {

    @NotBlank(message = "*** Name Cannot be BLANK ***")
    @Size(max = 7, min = 2, message = "*** Size should be between 2 and 7 characters ***")
    private String name;

    @NotNull
    @Positive(message = "Department id must be positive*****")
    private Integer departmentID;

    public EmployeeRequest() {
    }

    public String getName() {
        return name;
    }

    public Integer getDepartmentID() {
        return departmentID;
    }



}
