package com.example.LearningSpringBootApi.model;




import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@NamedEntityGraph(
        name = "Employee-Entity-Graph",
        attributeNodes = {
              @NamedAttributeNode("name"),
              @NamedAttributeNode("department")
        }
)
@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;

    @NotNull
    @ManyToOne(fetch =  FetchType.LAZY )
    private Department department;

    public Employee()
    {

    }

    public Employee(String name, Department department)
    {
        this.name = name;
        this.department = department;
    }

    public Employee(int id, String name, Department department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
