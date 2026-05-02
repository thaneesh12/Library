package com.example.demo.config;

import com.example.demo.entity.Department;
import com.example.demo.entity.Employee;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * DataInitializer populates the database with sample data on application startup.
 * Creates 10 departments and 10 employees.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public DataInitializer(DepartmentRepository departmentRepository,
                           EmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create 10 Departments
        Department d1 = new Department("Engineering", "Software Engineering Division", "Building A, Floor 3");
        Department d2 = new Department("Marketing", "Brand & Digital Marketing", "Building B, Floor 1");
        Department d3 = new Department("Human Resources", "People & Culture", "Building A, Floor 1");
        Department d4 = new Department("Finance", "Accounting & Financial Planning", "Building C, Floor 2");
        Department d5 = new Department("Sales", "Domestic & International Sales", "Building B, Floor 2");
        Department d6 = new Department("Operations", "Business Operations & Logistics", "Building D, Floor 1");
        Department d7 = new Department("Research", "R&D and Innovation Lab", "Building A, Floor 5");
        Department d8 = new Department("Legal", "Legal Affairs & Compliance", "Building C, Floor 3");
        Department d9 = new Department("Customer Support", "Client Services & Support", "Building B, Floor 3");
        Department d10 = new Department("IT Infrastructure", "Network & Systems Administration", "Building D, Floor 2");

        departmentRepository.save(d1);
        departmentRepository.save(d2);
        departmentRepository.save(d3);
        departmentRepository.save(d4);
        departmentRepository.save(d5);
        departmentRepository.save(d6);
        departmentRepository.save(d7);
        departmentRepository.save(d8);
        departmentRepository.save(d9);
        departmentRepository.save(d10);

        // Create 10 Employees
        employeeRepository.save(new Employee("Alice", "Johnson", "alice.johnson@company.com", "Senior Software Engineer", 95000.00, d1));
        employeeRepository.save(new Employee("Bob", "Smith", "bob.smith@company.com", "Marketing Manager", 78000.00, d2));
        employeeRepository.save(new Employee("Carol", "Williams", "carol.williams@company.com", "HR Specialist", 65000.00, d3));
        employeeRepository.save(new Employee("David", "Brown", "david.brown@company.com", "Financial Analyst", 72000.00, d4));
        employeeRepository.save(new Employee("Emma", "Davis", "emma.davis@company.com", "Sales Representative", 60000.00, d5));
        employeeRepository.save(new Employee("Frank", "Miller", "frank.miller@company.com", "Operations Coordinator", 58000.00, d6));
        employeeRepository.save(new Employee("Grace", "Wilson", "grace.wilson@company.com", "Research Scientist", 88000.00, d7));
        employeeRepository.save(new Employee("Henry", "Moore", "henry.moore@company.com", "Legal Counsel", 92000.00, d8));
        employeeRepository.save(new Employee("Irene", "Taylor", "irene.taylor@company.com", "Support Lead", 55000.00, d9));
        employeeRepository.save(new Employee("Jack", "Anderson", "jack.anderson@company.com", "System Administrator", 70000.00, d10));

        System.out.println("=== Sample data loaded: 10 Departments and 10 Employees ===");
    }
}
