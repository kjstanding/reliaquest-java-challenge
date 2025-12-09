package com.challenge.api.repository;

import com.challenge.api.model.Employee;
import java.util.List;
import java.util.UUID;

/**
 * Repository interface for Employee data access operations. Not currently implemented.
 */
public interface EmployeeRepository {

    /**
     * Retrieve all employees from the data store.
     *
     * @return List of all employees
     */
    List<Employee> findAllEmployees();

    /**
     * Find an employee by their UUID.
     *
     * @param uuid The unique identifier of the employee
     * @return Employee if found
     */
    Employee findEmployeeByUuid(UUID uuid);

    /**
     * Create a new employee in the data store.
     *
     * @param employee The employee to create
     * @return The created employee object
     */
    Employee createEmployee(Employee employee);
}
