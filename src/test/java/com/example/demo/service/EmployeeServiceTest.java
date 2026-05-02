package com.example.demo.service;

import com.example.demo.entity.Department;
import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for EmployeeService using JUnit 5 and Mockito.
 */
@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private Department department;
    private Employee employee1;
    private Employee employee2;

    @BeforeEach
    void setUp() {
        department = new Department("Engineering", "Software Engineering Division", "Building A");
        department.setId(1L);

        employee1 = new Employee("Alice", "Johnson", "alice@company.com", "Software Engineer", 90000.0, department);
        employee1.setId(1L);

        employee2 = new Employee("Bob", "Smith", "bob@company.com", "QA Engineer", 75000.0, department);
        employee2.setId(2L);
    }

    @Test
    @DisplayName("Should return all employees")
    void testGetAllEmployees() {
        when(employeeRepository.findAll()).thenReturn(Arrays.asList(employee1, employee2));

        List<Employee> result = employeeService.getAllEmployees();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Alice", result.get(0).getFirstName());
        verify(employeeRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return all employees with departments using inner join query")
    void testGetAllEmployeesWithDepartments() {
        when(employeeRepository.findAllEmployeesWithDepartments()).thenReturn(Arrays.asList(employee1, employee2));

        List<Employee> result = employeeService.getAllEmployeesWithDepartments();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertNotNull(result.get(0).getDepartment());
        assertEquals("Engineering", result.get(0).getDepartment().getName());
        verify(employeeRepository, times(1)).findAllEmployeesWithDepartments();
    }

    @Test
    @DisplayName("Should return employee by ID")
    void testGetEmployeeById() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee1));

        Employee result = employeeService.getEmployeeById(1L);

        assertNotNull(result);
        assertEquals("Alice", result.getFirstName());
        assertEquals("alice@company.com", result.getEmail());
        verify(employeeRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should throw RuntimeException when employee not found by ID")
    void testGetEmployeeByIdNotFound() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> employeeService.getEmployeeById(99L));

        assertEquals("Employee not found with id: 99", exception.getMessage());
        verify(employeeRepository, times(1)).findById(99L);
    }

    @Test
    @DisplayName("Should save a new employee successfully")
    void testSaveEmployee() {
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee1);

        Employee result = employeeService.saveEmployee(employee1);

        assertNotNull(result);
        assertEquals("Alice", result.getFirstName());
        verify(employeeRepository, times(1)).save(employee1);
    }

    @Test
    @DisplayName("Should throw DataIntegrityViolationException for duplicate email")
    void testSaveEmployeeDuplicateEmail() {
        when(employeeRepository.save(any(Employee.class)))
                .thenThrow(new DataIntegrityViolationException("Duplicate email"));

        DataIntegrityViolationException exception = assertThrows(DataIntegrityViolationException.class,
                () -> employeeService.saveEmployee(employee1));

        assertTrue(exception.getMessage().contains("alice@company.com"));
        verify(employeeRepository, times(1)).save(employee1);
    }

    @Test
    @DisplayName("Should update an existing employee successfully")
    void testUpdateEmployee() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee1));
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee1);

        Employee updatedData = new Employee("Alice", "Williams", "alice.w@company.com", "Senior Engineer", 100000.0, department);
        Employee result = employeeService.updateEmployee(1L, updatedData);

        assertNotNull(result);
        verify(employeeRepository, times(1)).findById(1L);
        verify(employeeRepository, times(1)).save(any(Employee.class));
    }

    @Test
    @DisplayName("Should find employees by department ID")
    void testGetEmployeesByDepartmentId() {
        when(employeeRepository.findByDepartmentId(1L)).thenReturn(Arrays.asList(employee1, employee2));

        List<Employee> result = employeeService.getEmployeesByDepartmentId(1L);

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(employeeRepository, times(1)).findByDepartmentId(1L);
    }
}
