package com.example.LearningSpringBootApi;

import com.example.LearningSpringBootApi.model.Department;
import com.example.LearningSpringBootApi.model.Employee;
import com.example.LearningSpringBootApi.repository.DepartmentRepository;
import com.example.LearningSpringBootApi.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class LearningSpringBootApiApplication {

	private final EmployeeRepository employeeRepository;
	private final DepartmentRepository departmentRepository;

	public LearningSpringBootApiApplication(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
		this.employeeRepository = employeeRepository;
		this.departmentRepository = departmentRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(LearningSpringBootApiApplication.class, args);
	}

	@Bean
	CommandLineRunner LoadData (EmployeeRepository employeeRepository)
	{
		return new CommandLineRunner() {
			@Override
			public void run(String... args) throws Exception {

				Department hr = new Department("HR");
				Department it = new Department("IT");
				Department finance = new Department("FINANCE");

				List<Department> departmentList = List.of(hr,it,finance);

				departmentRepository.saveAll(departmentList);

				List<Employee> employees = List.of(
						new Employee("Harsh Patel", hr),
						new Employee("Amit Shah", it),
						new Employee("Priya Sharma", hr),
						new Employee("Rahul Mehta", finance),
						new Employee("Neha Desai", it),
						new Employee("Jay Joshi", hr),
						new Employee("Riya Kapoor", finance),
						new Employee("Karan Verma", it),
						new Employee("Sneha Rao", hr),
						new Employee("Arjun Patel", finance),
						new Employee("Ananya Shah", it),
						new Employee("Vivek Mehta", hr),
						new Employee("Pooja Desai", finance),
						new Employee("Nikhil Joshi", it),
						new Employee("Simran Kaur", hr),
						new Employee("Rohan Kapoor", finance),
						new Employee("Meera Verma", it),
						new Employee("Dev Shah", hr),
						new Employee("Isha Mehta", finance),
						new Employee("Varun Rao", it),
						new Employee("Manish Gupta", hr),
						new Employee("Kavita Patel", it),
						new Employee("Sanjay Kumar", finance),
						new Employee("Divya Shah", hr),
						new Employee("Akash Mehta", it),
						new Employee("Priti Joshi", finance),
						new Employee("Naveen Rao", hr),
						new Employee("Komal Desai", it),
						new Employee("Rakesh Verma", finance),
						new Employee("Tina Kapoor", hr)
				);

				employeeRepository.saveAll(employees);
			}

		};
	}

}
