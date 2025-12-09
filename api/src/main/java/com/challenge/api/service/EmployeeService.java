package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.*;
import org.springframework.stereotype.Service;

/**
 * Service layer for Employee management. Returns mock data without any persistence.
 *
 * This service currently generates mock data. In a production environment, this service would delegate
 * data access operations to the EmployeeRepository interface.
 */
@Service
public class EmployeeService {

    /**
     * Retrieve all employees
     *
     * @return List of all employees
     */
    public List<Employee> getAllEmployees() {
        return createMockEmployees();
    }

    /**
     * Retrieve a single employee by UUID
     *
     * @param uuid The UUID of the employee
     * @return The employee with the given UUID
     */
    public Employee getEmployeeByUuid(UUID uuid) {
        EmployeeImpl employee = new EmployeeImpl();
        employee.setUuid(uuid);
        employee.setFirstName("Mock");
        employee.setLastName("Employee");
        employee.setEmail("mock.employee@example.com");
        employee.setAge(30);
        employee.setSalary(70000);
        employee.setJobTitle("Software Engineer");
        employee.setContractHireDate(Instant.now());

        return employee;
    }

    /**
     * Create a new employee
     *
     * @param employee The employee to create
     * @return The created employee object
     */
    public Employee createEmployee(Employee employee) {
        return employee;
    }

    /**
     * Create a list of mock employees.
     *
     * @return List of 3 mock employees
     */
    private List<Employee> createMockEmployees() {
        EmployeeImpl employee1 = new EmployeeImpl();
        employee1.setUuid(UUID.randomUUID());
        employee1.setFirstName("John");
        employee1.setLastName("Doe");
        employee1.setEmail("john.doe@example.com");
        employee1.setAge(30);
        employee1.setSalary(75000);
        employee1.setJobTitle("Software Engineer");
        employee1.setContractHireDate(Instant.parse("2020-01-15T00:00:00Z"));

        EmployeeImpl employee2 = new EmployeeImpl();
        employee2.setUuid(UUID.randomUUID());
        employee2.setFirstName("Jane");
        employee2.setLastName("Smith");
        employee2.setEmail("jane.smith@example.com");
        employee2.setAge(28);
        employee2.setSalary(80000);
        employee2.setJobTitle("Senior Software Engineer");
        employee2.setContractHireDate(Instant.parse("2019-06-01T00:00:00Z"));

        EmployeeImpl employee3 = new EmployeeImpl();
        employee3.setUuid(UUID.randomUUID());
        employee3.setFirstName("Bob");
        employee3.setLastName("Johnson");
        employee3.setEmail("bob.johnson@example.com");
        employee3.setAge(35);
        employee3.setSalary(95000);
        employee3.setJobTitle("Engineering Manager");
        employee3.setContractHireDate(Instant.parse("2018-03-20T00:00:00Z"));

        return Arrays.asList(employee1, employee2, employee3);
    }
}
