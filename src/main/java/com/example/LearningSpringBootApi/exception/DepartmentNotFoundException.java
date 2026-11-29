package com.example.LearningSpringBootApi.exception;

public class DepartmentNotFoundException extends RuntimeException{

    public DepartmentNotFoundException(String message)
    {
        super(message);
    }
}
