package com.example.LearningSpringBootApi.services;

import com.example.LearningSpringBootApi.dto.EmployeeResponse;
import com.example.LearningSpringBootApi.exception.EmployeeNotFoundException;
import com.example.LearningSpringBootApi.model.Department;
import com.example.LearningSpringBootApi.model.Employee;
import com.example.LearningSpringBootApi.repository.DepartmentRepository;
import com.example.LearningSpringBootApi.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import javax.swing.text.html.Option;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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

    @Test
    void testingEmployeeByIDExist()
    {
        Department department = new Department();
        department.setDepartmentName("IT");

        Employee employee = new Employee();
        employee.setId(1);
        employee.setName("Harsh");
        employee.setDepartment(department);

        when(employeeRepository.findById(1)).thenReturn(Optional.of(employee));
        //verify(employeeRepository).findById(1);
        ResponseEntity<EmployeeResponse> employeeResponseResponseEntity = helloService.getEmployByID(1);
        verify(employeeRepository).findById(1);
        EmployeeResponse employeeResponse = employeeResponseResponseEntity.getBody();

        assertEquals(employee.getId() , employeeResponse.getId());
        assertEquals(employee.getName(), employeeResponse.getName());
        assertEquals(employee.getDepartment().getDepartmentName() , employeeResponse.getDepartment());


    }


    @Test
    void testingEmployeeIdNotFound()
    {
        when(employeeRepository.findById(99))
                .thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, ()->{
            helloService.getEmployByID(99);
        });
    }
}