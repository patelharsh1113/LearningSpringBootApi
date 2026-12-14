package com.example.LearningSpringBootApi.services;

import com.example.LearningSpringBootApi.repository.DepartmentRepository;
import com.example.LearningSpringBootApi.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class HelloServiceTest {

    @Mock
    EmployeeRepository employeeRepository;

    @Mock
    DepartmentRepository departmentRepository;

    @InjectMocks
    HelloService helloService;

    @Test
    void testGreetingService() {

        String result = helloService.greetingService("Harsh");

        assertEquals(
                "Welcome Harsh! You are learning Spring Boot.",
                result
        );
    }
}