package com.example.LearningSpringBootApi.services;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import com.example.LearningSpringBootApi.dao.EmployeeDao;
import jakarta.persistence.EntityGraph;
import jakarta.persistence.EntityManager;
import org.hibernate.boot.model.naming.IllegalIdentifierException;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.example.LearningSpringBootApi.dto.DepartmentResponse;
import com.example.LearningSpringBootApi.dto.EmployeeRequest;
import com.example.LearningSpringBootApi.dto.EmployeeResponse;
import com.example.LearningSpringBootApi.dto.EmployeeSummaryResponse;
import com.example.LearningSpringBootApi.exception.DepartmentNotFoundException;
import com.example.LearningSpringBootApi.exception.EmployeeNotFoundException;
import com.example.LearningSpringBootApi.model.Department;
import com.example.LearningSpringBootApi.model.Employee;
import com.example.LearningSpringBootApi.repository.DepartmentRepository;
import com.example.LearningSpringBootApi.repository.EmployeeRepository;

import javax.swing.text.html.Option;

@Service
public class HelloService {

    private EmployeeRepository employeeRepository;
    private DepartmentRepository departmentRepository;


    public HelloService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository ) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }




    public String greetingService(String name)
    {
        return "Welcome " + name + "! You are learning Spring Boot.";
    }


    public Employee getEmployee()
    {
        return new Employee(1,"Harsh", null);
    }


    public ResponseEntity<EmployeeResponse> getEmployByID(int id)  {
        Employee e = employeeRepository.findById(id).orElseThrow(new Supplier<RuntimeException>() {
            @Override
            public RuntimeException get() {
                return new EmployeeNotFoundException("Employee Not Found");
            }
        });

            EmployeeResponse er = this.toEmployeeResponse(e);
            return ResponseEntity.status(HttpStatus.OK).body(er);

    }


    public ResponseEntity<List<EmployeeResponse>> getAllEmployee()
    {
         List<EmployeeResponse> er =   employeeRepository.findAllWithDepartment().stream().map(this::toEmployeeResponse).toList();
         if(er.size() != 0)
         {
             return ResponseEntity.status(HttpStatus.OK).body(er);
         }
         else {
             return ResponseEntity.status(HttpStatus.NOT_FOUND).body(er);
         }

    }

    public ResponseEntity<List<DepartmentResponse>> getAllDepartments()
    {
        List<DepartmentResponse> departmentResponseList = departmentRepository.findAll().stream().map(this::toDepartmentResponse).toList();

        if(departmentResponseList.isEmpty())
        {
            throw new DepartmentNotFoundException("NO DEPARTMENT EXIST");

        }
        return ResponseEntity.status(HttpStatus.OK).body(departmentResponseList);
    }


    public ResponseEntity<EmployeeResponse> createEmployee(EmployeeRequest empreq) {

        Department dep = this.toDepartment(empreq.getDepartmentID());
        Employee emp = new Employee();
        emp.setName(empreq.getName());
        emp.setDepartment(dep);
        EmployeeResponse er = this.toEmployeeResponse(employeeRepository.save(emp));
        return ResponseEntity.status(HttpStatus.CREATED).body(er);
    }


    public ResponseEntity<List<EmployeeResponse>> insertAllEmployee(List<EmployeeRequest> emps)
    {
        List<Employee> e = emps.stream().map(this::toEmployee).toList();
        List<EmployeeResponse> er =  employeeRepository.saveAll(e).stream().map(this::toEmployeeResponse).toList();
        return ResponseEntity.status(HttpStatus.CREATED).body(er);

    }

    public ResponseEntity<EmployeeResponse> updateEmployeeDetials(int id, EmployeeRequest emp) {
        Department dep = this.toDepartment(emp.getDepartmentID());
        Employee ep = employeeRepository.findById(id).orElseThrow(new Supplier<RuntimeException>() {
            @Override
            public RuntimeException get() {
                return new EmployeeNotFoundException("Employee Not Found - POST METHOD");
            }
        });

           ep.setName(emp.getName());
           ep.setDepartment(dep);
           ep = employeeRepository.save(ep);
            EmployeeResponse employeeResponse = this.toEmployeeResponse(ep);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(employeeResponse);
    }

   @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteEmployee(int id)
    {
        Employee e =  employeeRepository.findById(id).orElseThrow(new Supplier<RuntimeException>() {
            @Override
            public RuntimeException get() {
                return new EmployeeNotFoundException("Employee Not Found - delete METHOD");
            }
        });

            employeeRepository.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).body("Employee deleted");

    }


    public DepartmentResponse getDepartmentByID(int dep_id)
    {

        Department dep =  departmentRepository.findById(dep_id).orElseThrow(() -> new DepartmentNotFoundException("Department Not Found"));
        return this.toDepartmentResponse(dep);

    }

    public ResponseEntity<List<EmployeeResponse>> getEmployeeByName(String name)
    {
         List<Employee> e = employeeRepository.findByName(name).get();
         if (e.isEmpty()) {
             throw new EmployeeNotFoundException("EMPLOYEE NOT FOUND EXCEPTION - **NAME***");
         }
         List<EmployeeResponse> epr = e.stream().map(this::toEmployeeResponse).toList();

         return ResponseEntity.status(HttpStatus.OK).body(epr);

    }


    public ResponseEntity<List<DepartmentResponse>> getDepartmentNameContaining(String substr)
    {
        List<Department> d = departmentRepository.findByDepartmentNameContaining(substr);
        if(d.isEmpty())
        {
            throw new DepartmentNotFoundException("DEPARTMENT NOT FOUND EXCEPTION ** CONTAINING **");
        }
        List<DepartmentResponse> dr = d.stream().map(this::toDepartmentResponse).toList();

        return ResponseEntity.status(HttpStatus.OK).body(dr);


    }

    public ResponseEntity<List<EmployeeResponse>> findBydNameContainingNameAndDepartmentId(String name, int did)
    {
           List<Employee> emp = employeeRepository.findByNameContainingAndDepartmentId(name,did);

           if(emp.isEmpty())
           {
               throw new EmployeeNotFoundException("EMPLOYEE NOT FOUND EXCEPTION");
           }
           List<EmployeeResponse> er =  emp.stream().map(this::toEmployeeResponse).toList();

           return ResponseEntity.status(HttpStatus.OK).body(er);
    }


    public ResponseEntity<List<EmployeeResponse>> findBydNameContainingNameAndDepartmentNameContaining(String name, String departmentName)
    {
        List<Employee> emp = employeeRepository.findByNameContainingAndDepartment_DepartmentNameContaining(name,departmentName);

        if(emp.isEmpty())
        {
            throw new EmployeeNotFoundException("EMPLOYEE NOT FOUND EXCEPTION");
        }

        List<EmployeeResponse> er =  emp.stream().map(this::toEmployeeResponse).toList();

        return ResponseEntity.status(HttpStatus.OK).body(er);
    }


    public ResponseEntity<List<DepartmentResponse>> findByDepartmentNameContainingIgnoreCase(String st)
    {
        List<Department> departmentList = departmentRepository.findByDepartmentNameContainingIgnoreCase(st);
        if(departmentList.isEmpty())
        {
            throw new DepartmentNotFoundException("DEPARTMENT NOT FOUND");
        }
        List<DepartmentResponse> departmentResponseList = departmentList.stream().map(this::toDepartmentResponse).toList();

        return ResponseEntity.status(HttpStatus.OK).body(departmentResponseList);
    }


    public ResponseEntity<List<EmployeeResponse>> findBydNameQuery(String name)
    {
        List<EmployeeResponse> employeeResponseList = employeeRepository.findEmployeesByName(name).stream().map(this::toEmployeeResponse).toList();
        if(employeeResponseList.isEmpty()){
            throw new EmployeeNotFoundException("NO EMPLOYEE FOUND WITH NAME :"+name);
        }
        return ResponseEntity.status(HttpStatus.OK).body(employeeResponseList);
    }


    public ResponseEntity<List<EmployeeResponse>> listAllEmployeeForPage(int pageNumb)
    {
        List<EmployeeResponse>  employeeResponseList =   employeeRepository.listAllEmployeeForPage(pageNumb).stream().map(this::toEmployeeResponse).toList();
        if(employeeResponseList.isEmpty())
        {
            throw new EmployeeNotFoundException("NO EMPLOYEE FOR FOR PAGE");
        }
        return ResponseEntity.status(HttpStatus.OK).body(employeeResponseList);
    }

    public ResponseEntity<List<EmployeeResponse>> getAllEmployee2()
    {
        List<EmployeeResponse> er =   employeeRepository.findAllWithDepartment2().stream().map(this::toEmployeeResponse).toList();
        if(er.size() != 0)
        {
            return ResponseEntity.status(HttpStatus.OK).body(er);
        }
        else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(er);
        }

    }

    public Page<EmployeeResponse> getEmployeesPage(int page, int size, String direction, String sortby) {

        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }
        if (size > 100) {
            throw new IllegalArgumentException(
                    "Page size cannot exceed 100");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Page size must be greater than zero");
        }

        if(!direction.equals("asc") &&   !direction.equals("desc")) {
            throw new IllegalArgumentException("DIRECTION NOT SUPPORTED");
        }

        Sort sort = direction.equals("desc") ? Sort.by(sortby).descending() :Sort.by(sortby).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        //Page<Employee> employeePage = employeeRepository.findAllByOrderByIdAsc(pageable);
        Page<Employee> employeePage = employeeRepository.findAllWithDepartment3(pageable);

        return this.toEmployeeResponsePage(employeePage);
     
    }


    public ResponseEntity<Page<EmployeeSummaryResponse>> findEmployeeSummary()
    {
        Pageable pageable = PageRequest.of(0,5);
        Page<EmployeeSummaryResponse> employeeSummaryResponseList =  employeeRepository.findEmployeeSummary(pageable);
        if(employeeSummaryResponseList.isEmpty())
        {
            throw new EmployeeNotFoundException("EMPLOYEE NOT FOUND WITH DEPARTMENT");
        }

        return ResponseEntity.status(HttpStatus.OK).body(employeeSummaryResponseList);
    }


    public ResponseEntity<Slice<EmployeeSummaryResponse>> findEmployeeSummary2()
    {
        Pageable pageable = PageRequest.of(0,5);

        Slice<EmployeeSummaryResponse> employeeSummaryResponseList =  employeeRepository.findEmployeeSummary2(pageable);
        if(employeeSummaryResponseList.isEmpty())
        {
            throw new EmployeeNotFoundException("EMPLOYEE NOT FOUND WITH DEPARTMENT");
        }

        return ResponseEntity.status(HttpStatus.OK).body(employeeSummaryResponseList);
    }


    public ResponseEntity<EmployeeResponse> findEmployeeBuId(int id)
    {

           Optional<Employee> emp =   employeeRepository.findByIdd(id);
           if(emp.isPresent())
           {
               EmployeeResponse employeeResponseEntity = this.toEmployeeResponse(emp.get());
               return ResponseEntity.status(HttpStatus.OK).body(employeeResponseEntity);

           }
           return ResponseEntity.status(HttpStatus.OK).body(null);
    }

    ///////////////////////////////////////////////////////////////////******UTILITY METHODS******//////////////////////////////////////////////////////////////////////////

    public EmployeeResponse toEmployeeResponse(Employee emp)
    {
        return new EmployeeResponse(emp.getId(), emp.getName(), emp.getDepartment().getDepartmentName());
    }


    public EmployeeSummaryResponse toEmployeeSummaryResponse(Employee employee)
    {
        return new EmployeeSummaryResponse(employee.getId(), employee.getName());
    }


    public Employee toEmployee(EmployeeRequest emp)
    {
        Department dep = this.toDepartment(emp.getDepartmentID());
        Employee e = new Employee(emp.getName(),dep);
        return e;
    }

    public Department toDepartment(int dep_id)
    {

        return departmentRepository.findById(dep_id).orElseThrow(() -> new DepartmentNotFoundException("Department Not Found"));
    }


    public DepartmentResponse toDepartmentResponse(Department department)
    {
        List<EmployeeSummaryResponse> employees = department.getEmployees().stream().map(this::toEmployeeSummaryResponse).toList();

        DepartmentResponse depres = new DepartmentResponse(department.getDepartmentName(), department.getId(), employees);
        return  depres;

    }

    public ResponseEntity<List<EmployeeResponse>> searchByNameAndDepartmentName(String ename, String departmentName)
    {
        List<Employee> employeeList = employeeRepository.searchByNameAndDepartmentName(ename,departmentName);


        if(employeeList.isEmpty())
       {
           throw new EmployeeNotFoundException("NO EMPLOYEE FOUND WITH DEPARTMENT");
       }
        List<EmployeeResponse> employeeResponseList = employeeList.stream().map(this::toEmployeeResponse).toList();
       return ResponseEntity.status(HttpStatus.OK).body(employeeResponseList);

    }


    Page<EmployeeResponse> toEmployeeResponsePage(Page<Employee> employeePage)
    {
        return employeePage.map((emp)->{
            return new EmployeeResponse(emp.getId(), emp.getName(), emp.getDepartment().getDepartmentName());
        });
    }






//    @Transactional
//    public void testTransaction() {
//
//        Employee employee = new Employee();
//        employee.setName("Transaction Test");
//        employee.setDepartment(departmentRepository.findById(1).orElse(null));
//
//        employeeRepository.save(employee);
//
//        // Uncomment this to test rollback
//        // throw new RuntimeException("Something went wrong!");
//    }
}

