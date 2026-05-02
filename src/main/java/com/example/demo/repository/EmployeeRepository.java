package com.example.demo.repository;

import com.example.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Employee entity.
 * Extends JpaRepository to provide standard CRUD operations.
 * Includes custom query methods.
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    /**
     * Custom query that performs an INNER JOIN between Employee and Department.
     * Returns all employees along with their associated department information.
     *
     * @return list of employees with department data loaded
     */
    @Query("SELECT e FROM Employee e INNER JOIN e.department d")
    List<Employee> findAllEmployeesWithDepartments();

    /**
     * Find employees by department id.
     *
     * @param departmentId the department id
     * @return list of employees in the given department
     */
    List<Employee> findByDepartmentId(Long departmentId);

    /**
     * Find an employee by email.
     *
     * @param email the employee email
     * @return the employee if found
     */
    Employee findByEmail(String email);
}
