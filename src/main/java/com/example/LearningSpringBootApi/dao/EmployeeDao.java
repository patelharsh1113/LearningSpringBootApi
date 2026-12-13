package com.example.LearningSpringBootApi.dao;

import com.example.LearningSpringBootApi.model.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDao {

    @PersistenceContext
    private EntityManager entityManager;

    public Employee findById(int id) {
        return entityManager.find(Employee.class, id);
    }

    public void save(Employee employee) {
        entityManager.persist(employee);
    }

    public void delete(Employee employee) {
        entityManager.remove(employee);
    }
}
