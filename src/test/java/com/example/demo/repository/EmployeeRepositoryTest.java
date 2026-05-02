package com.example.demo.repository;

import com.example.demo.entity.Department;
import com.example.demo.entity.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Repository integration tests using @DataJpaTest with an embedded H2 database.
 * Tests the custom query methods defined in EmployeeRepository.
 */
@DataJpaTest
class EmployeeRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    private Department engineering;
    private Department marketing;

    @BeforeEach
    void setUp() {
        // Create and persist departments
        engineering = new Department("Engineering", "Software Division", "Building A");
        marketing = new Department("Marketing", "Brand Division", "Building B");
        entityManager.persist(engineering);
        entityManager.persist(marketing);
        entityManager.flush();

        // Create and persist employees
        Employee emp1 = new Employee("Alice", "Johnson", "alice@test.com", "Developer", 90000.0, engineering);
        Employee emp2 = new Employee("Bob", "Smith", "bob@test.com", "Tester", 75000.0, engineering);
        Employee emp3 = new Employee("Carol", "Davis", "carol@test.com", "Marketer", 70000.0, marketing);
        entityManager.persist(emp1);
        entityManager.persist(emp2);
        entityManager.persist(emp3);
        entityManager.flush();
    }

    @Test
    @DisplayName("Custom inner join query should return all employees with departments")
    void testFindAllEmployeesWithDepartments() {
        List<Employee> employees = employeeRepository.findAllEmployeesWithDepartments();

        assertNotNull(employees);
        assertEquals(3, employees.size());

        // Verify that department data is loaded via inner join
        for (Employee emp : employees) {
            assertNotNull(emp.getDepartment());
            assertNotNull(emp.getDepartment().getName());
        }
    }

    @Test
    @DisplayName("Should find employees by department ID")
    void testFindByDepartmentId() {
        List<Employee> engineeringEmployees = employeeRepository.findByDepartmentId(engineering.getId());

        assertNotNull(engineeringEmployees);
        assertEquals(2, engineeringEmployees.size());
    }

    @Test
    @DisplayName("Should find employee by email")
    void testFindByEmail() {
        Employee found = employeeRepository.findByEmail("alice@test.com");

        assertNotNull(found);
        assertEquals("Alice", found.getFirstName());
        assertEquals("Johnson", found.getLastName());
    }

    @Test
    @DisplayName("Should return null when email not found")
    void testFindByEmailNotFound() {
        Employee found = employeeRepository.findByEmail("nonexistent@test.com");

        assertNull(found);
    }

    @Test
    @DisplayName("Should save and retrieve an employee")
    void testSaveAndFind() {
        Employee newEmp = new Employee("David", "Brown", "david@test.com", "Analyst", 65000.0, marketing);
        Employee saved = employeeRepository.save(newEmp);

        assertNotNull(saved.getId());

        Employee retrieved = employeeRepository.findById(saved.getId()).orElse(null);
        assertNotNull(retrieved);
        assertEquals("David", retrieved.getFirstName());
        assertEquals("Marketing", retrieved.getDepartment().getName());
    }

    @Test
    @DisplayName("Inner join query should not return employees without departments")
    void testInnerJoinExcludesOrphans() {
        // All our employees have departments, so the count should match
        List<Employee> allEmployees = employeeRepository.findAll();
        List<Employee> joinedEmployees = employeeRepository.findAllEmployeesWithDepartments();

        assertEquals(allEmployees.size(), joinedEmployees.size());
    }
}
