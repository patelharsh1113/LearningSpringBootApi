package com.example.LearningSpringBootApi.repository;


import com.example.LearningSpringBootApi.dto.EmployeeSummaryResponse;
import com.example.LearningSpringBootApi.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    Optional<List<Employee>>  findByName(String name);

    List<Employee> findByNameContainingAndDepartmentId(String name,int departmentId);

     List<Employee> findByNameContainingAndDepartment_DepartmentNameContaining(String name, String departmentName);

     @Query("SELECT e FROM Employee e WHERE e.name = :name")
     List<Employee> findEmployeesByName(@Param("name") String name);

     @Query("""
            SELECT e FROM Employee e
                WHERE LOWER(e.name) LIKE LOWER(CONCAT('%', :ename, '%'))
                  AND CONCAT('%', :departmentName ,'%') is null OR LOWER(e.department.departmentName)
                      LIKE LOWER(CONCAT('%', :departmentName, '%'))
        """)
     List<Employee> searchByNameAndDepartmentName(@Param("ename") String ename, @Param("departmentName") String departmentName);


     @Query(
             """
            select e from Employee e 
            order by e.id
            LIMIT 5 OFFSET :pagenumb  
            """
     )
     List<Employee> listAllEmployeeForPage(@Param("pagenumb") int pagenumb);



    Page<Employee> findAllByOrderByIdAsc(Pageable pageable);



    // fetch all the department together with Employee
    @Query("""
    SELECT e
    FROM Employee e
    JOIN FETCH e.department
    """)
    List<Employee> findAllWithDepartment();


    @EntityGraph(attributePaths = {"department"})
    @Query("""
    SELECT e
    FROM Employee e
    """)
    List<Employee> findAllWithDepartment2();



    @EntityGraph(attributePaths = {"department"})
    @Query("""
    SELECT e
    FROM Employee e
    """)
    Page<Employee> findAllWithDepartment3(Pageable pageable);



    @Query(
            """
            select new com.example.LearningSpringBootApi.dto.EmployeeSummaryResponse(e.id, e.name)
            from Employee e
"""
    )
    Page<EmployeeSummaryResponse> findEmployeeSummary(Pageable pageable);




    @Query(
            """
            select new com.example.LearningSpringBootApi.dto.EmployeeSummaryResponse(e.id, e.name)
            from Employee e
"""
    )
    Slice<EmployeeSummaryResponse> findEmployeeSummary2(Pageable pageable);



    @EntityGraph(value = "Employee-Entity-Graph", type = EntityGraph.EntityGraphType.FETCH)
    @Query(
            """
    select e
    from Employee e
    where e.id = :id
"""
    )
    Optional<Employee> findByIdd(@Param("id") int id);

}
