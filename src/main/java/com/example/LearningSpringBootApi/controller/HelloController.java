package com.example.LearningSpringBootApi.controller;

import java.util.List;

import com.example.LearningSpringBootApi.dto.EmployeeSummaryResponse;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Slice;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.LearningSpringBootApi.dto.DepartmentResponse;
import com.example.LearningSpringBootApi.dto.EmployeeRequest;
import com.example.LearningSpringBootApi.dto.EmployeeResponse;
import com.example.LearningSpringBootApi.model.Employee;
import com.example.LearningSpringBootApi.services.HelloService;

import jakarta.validation.Valid;

@RestController
public class HelloController {

    private HelloService helloService;

    HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping("/hello")
    public String hello()
    {
        return "Hello Harsh";
    }

    @GetMapping("/hello/{name}")
    public String hello2(@PathVariable String name)
    {
            return helloService.greetingService(name);
    }

    @GetMapping("/employee")
    public Employee getEmployee()
    {
        return helloService.getEmployee();
    }


    @GetMapping("/employee/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeByID(@PathVariable int id)
    {
        return helloService.getEmployByID(id);
    }


    @GetMapping("/employees")
    public ResponseEntity<List<EmployeeResponse>> getEmployees()
    {
        return helloService.getAllEmployee();
    }


    @PostMapping("/employee")
    public ResponseEntity<EmployeeResponse> createEMployee(@Valid @RequestBody EmployeeRequest empreq)
    {
        return helloService.createEmployee(empreq);
    }

    @PostMapping("/employees")
    public ResponseEntity<List<EmployeeResponse>>  insertAllEmployees(@Valid @RequestBody List<EmployeeRequest> emps)
    {
        return helloService.insertAllEmployee(emps);
    }

    @PutMapping("/employee/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployeeDetials( @PathVariable int id ,@Valid @RequestBody EmployeeRequest emp)
    {
        return helloService.updateEmployeeDetials(id,emp);
    }

    @DeleteMapping("/employee/{id}")
    // Method-level authorization requires ADMIN even if the request also passes URL authorization.
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteEmployee(@PathVariable  int id)
    {
        return helloService.deleteEmployee(id);
    }

    @GetMapping("/department/{id}")
    public DepartmentResponse getDepartmentByID(@PathVariable int id)
    {
        return helloService.getDepartmentByID(id);
    }




    @GetMapping("/employeeName/{name}")
    public ResponseEntity<List<EmployeeResponse>> getEmployeeByName(@PathVariable  String name)
    {
        return helloService.getEmployeeByName(name);
    }

    @GetMapping("/departmentSubstr/{substr}")
    public ResponseEntity<List<DepartmentResponse>> getDepartmentNameContaining(@PathVariable String substr)
    {
        return helloService.getDepartmentNameContaining(substr);
    }

    @GetMapping("/employeeSubstrAndDeptId/name={name}&did={did}")
    public ResponseEntity<List<EmployeeResponse>> findBydNameContainingNameAndDepartmentId(@PathVariable  String name, @PathVariable int did)
    {
        return helloService.findBydNameContainingNameAndDepartmentId(name,did);
    }

    @GetMapping("/employeeSubstrAndDeptmentNameSubstr/name={name}&dname={dname}")
    public ResponseEntity<List<EmployeeResponse>> findBydNameContainingNameAndDepartmentNameContaining(@PathVariable String name, @PathVariable String dname)
    {
        return helloService.findBydNameContainingNameAndDepartmentNameContaining(name,dname);
    }

    @GetMapping("/departmentSubstrCaseInsensitivity/{substr}")
    public ResponseEntity<List<DepartmentResponse>> findByDepartmentNameContainingIgnoreCase(@PathVariable String substr)
    {
        return  helloService.findByDepartmentNameContainingIgnoreCase(substr);
    }


    @GetMapping("/alldepartments")
    public ResponseEntity<List<DepartmentResponse>> getAllDepartments()
    {
        return helloService.getAllDepartments();
    }

    @GetMapping("/findEmployeeByNameQuery/{name}")
    public ResponseEntity<List<EmployeeResponse>> findBydNameQuery(@PathVariable String name)
    {
        return helloService.findBydNameQuery(name);
    }

    @GetMapping("/searchByNameAndDepartmentName/search")
    ResponseEntity<List<EmployeeResponse>> searchByNameAndDepartmentName(@RequestParam  String name, @RequestParam(required = false) String department)
    {
        return helloService.searchByNameAndDepartmentName( name,  department);
    }

    @GetMapping("/ListAllEmployeeForPage/search")
     ResponseEntity<List<EmployeeResponse>> listAllEmployeeForPage(@RequestParam int pageNumb)
     {
         return helloService.listAllEmployeeForPage(pageNumb*5);
     }


    @GetMapping("/getEmployeesPage/pg")
    Page<EmployeeResponse> getEmployeesPage(@RequestParam int page,@RequestParam int size ,@RequestParam  String direction,@RequestParam  String sortby)
    {
            return helloService.getEmployeesPage(page, size, direction, sortby);
    }


    @GetMapping("/employees2")
    public ResponseEntity<List<EmployeeResponse>> getEmployees2()
    {
        return helloService.getAllEmployee2();
    }

    @GetMapping("/findDirectEmployeeSummary")
    ResponseEntity<Page<EmployeeSummaryResponse>> findEmployeeSummary()
    {
        return helloService.findEmployeeSummary();
    }


    @GetMapping("/findDirectEmployeeSummary2")
    ResponseEntity<Slice<EmployeeSummaryResponse>> findEmployeeSummary2()
    {
        return helloService.findEmployeeSummary2();
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "Welcome Admin! You have access to the dashboard.";
    }

    @GetMapping("/admin/test")
    public String adminTest() {
        return "Admin access successful";
    }



    @GetMapping("/debug/auth")
    public String checkAuthentication(Authentication authentication) {

        if (authentication == null) {
            return "Authentication is null";
        }
        return "Username: " + authentication.getName()
                + " | Authorities: " + authentication.getAuthorities();
    }


    @GetMapping("/me")
    public String currentUser() {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return "Hello " + username;
    }

    @GetMapping("/me2")
    public String currentUser(
            @AuthenticationPrincipal UserDetails user) {

        return "Hello " + user.getUsername() + " " +user.getAuthorities();
    }

    @GetMapping("/employeeBydID")
    public ResponseEntity<EmployeeResponse> findEmpDAO(@RequestParam int id)
    {
        return  helloService.findEmployeeBuId(id);
    }

//    @GetMapping("/transaction-test")
//    public String testTransaction() {
//
//        helloService.testTransaction();
//
//        return "Transaction completed";
//    }
}
