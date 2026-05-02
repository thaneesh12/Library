package com.example.demo.service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for managing Employee business logic.
 * Acts as an intermediary between the controller and repository layers.
 */
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    /**
     * Retrieve all employees.
     *
     * @return list of all employees
     */
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    /**
     * Retrieve all employees with their department data using a custom INNER JOIN query.
     *
     * @return list of employees with department info
     */
    public List<Employee> getAllEmployeesWithDepartments() {
        return employeeRepository.findAllEmployeesWithDepartments();
    }

    /**
     * Retrieve an employee by its ID.
     *
     * @param id the employee ID
     * @return the employee if found
     * @throws RuntimeException if employee not found
     */
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    /**
     * Save a new employee to the database.
     * Handles DataIntegrityViolationException for duplicate emails.
     *
     * @param employee the employee to save
     * @return the saved employee
     * @throws DataIntegrityViolationException if an employee with the same email already exists
     */
    public Employee saveEmployee(Employee employee) {
        try {
            return employeeRepository.save(employee);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException(
                    "An employee with the email '" + employee.getEmail() + "' already exists.");
        }
    }

    /**
     * Update an existing employee.
     *
     * @param id       the ID of the employee to update
     * @param employee the updated employee data
     * @return the updated employee
     */
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existing = getEmployeeById(id);
        existing.setFirstName(employee.getFirstName());
        existing.setLastName(employee.getLastName());
        existing.setEmail(employee.getEmail());
        existing.setJobTitle(employee.getJobTitle());
        existing.setSalary(employee.getSalary());
        existing.setDepartment(employee.getDepartment());
        try {
            return employeeRepository.save(existing);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException(
                    "An employee with the email '" + employee.getEmail() + "' already exists.");
        }
    }

    /**
     * Find employees by department ID.
     *
     * @param departmentId the department ID
     * @return list of employees in the department
     */
    public List<Employee> getEmployeesByDepartmentId(Long departmentId) {
        return employeeRepository.findByDepartmentId(departmentId);
    }
}
