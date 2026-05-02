# Employee Management System — Spring Boot Application

## 1. Introduction

This document explains the approach, design, and implementation of a **Spring Boot MVC application** that manages two entities: **Department** and **Employee**. The application supports **Create, Read, and Update (CRU)** operations via a web interface built with JSP pages, styled with custom CSS.

**Technology Stack:**
- **Backend:** Spring Boot 3.2.5, Spring MVC, Spring Data JPA
- **Frontend:** JSP (JavaServer Pages) with JSTL, HTML5, CSS3
- **Database:** H2 (In-Memory) — auto-configured, no installation needed
- **Testing:** JUnit 5, Mockito, @DataJpaTest
- **Build Tool:** Maven

---

## 2. Entity Relationship Design

### Entities

| Entity       | Key Attributes                                          |
|-------------|--------------------------------------------------------|
| **Department** | id (PK), name (unique), description, location          |
| **Employee**   | id (PK), firstName, lastName, email (unique), jobTitle, salary, department_id (FK) |

### Relationship

- **Department → Employee**: One-to-Many (`@OneToMany`)
- **Employee → Department**: Many-to-One (`@ManyToOne`)

A single Department can have many Employees, but each Employee belongs to exactly one Department.

### ER Diagram (Textual)

```
┌──────────────────┐          ┌──────────────────────┐
│   DEPARTMENTS    │          │     EMPLOYEES        │
├──────────────────┤          ├──────────────────────┤
│ id (PK)          │◄────┐    │ id (PK)              │
│ name (UNIQUE)    │     │    │ first_name           │
│ description      │     │    │ last_name            │
│ location         │     └────│ department_id (FK)   │
└──────────────────┘          │ email (UNIQUE)       │
                              │ job_title            │
                              │ salary               │
                              └──────────────────────┘
```

---

## 3. Implementation Details

### 3.1 Project Structure

```
spring-boot-employee-mgmt/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── DemoApplication.java          # Main entry point
│   │   │   ├── config/
│   │   │   │   └── DataInitializer.java      # Populates 10 rows per table
│   │   │   ├── entity/
│   │   │   │   ├── Department.java           # JPA Entity
│   │   │   │   └── Employee.java             # JPA Entity
│   │   │   ├── repository/
│   │   │   │   ├── DepartmentRepository.java # JpaRepository
│   │   │   │   └── EmployeeRepository.java   # JpaRepository + custom query
│   │   │   ├── service/
│   │   │   │   ├── DepartmentService.java    # Business logic
│   │   │   │   └── EmployeeService.java      # Business logic
│   │   │   └── controller/
│   │   │       ├── HomeController.java       # Root redirect
│   │   │       ├── EmployeeController.java   # CRUD endpoints
│   │   │       └── DepartmentController.java # CRUD endpoints
│   │   ├── resources/
│   │   │   ├── application.properties        # Configuration
│   │   │   └── static/css/style.css          # Stylesheet
│   │   └── webapp/WEB-INF/jsp/
│   │       ├── employee-list.jsp             # List all employees
│   │       ├── employee-create.jsp           # Add employee form
│   │       ├── employee-update.jsp           # Edit employee form
│   │       ├── dept-list.jsp                 # List all departments
│   │       ├── dept-create.jsp               # Add department form
│   │       └── dept-update.jsp               # Edit department form
│   └── test/
│       ├── java/com/example/demo/
│       │   ├── DemoApplicationTests.java
│       │   ├── service/
│       │   │   └── EmployeeServiceTest.java  # Unit tests (Mockito)
│       │   └── repository/
│       │       └── EmployeeRepositoryTest.java # Integration tests
│       └── resources/
│           └── application.properties        # Test config
└── report.md                                 # This document
```

---

### 3.2 Populate Database

The `DataInitializer.java` class implements `CommandLineRunner` and runs automatically when the application starts. It creates:
- **10 Departments** (Engineering, Marketing, HR, Finance, Sales, Operations, Research, Legal, Customer Support, IT Infrastructure)
- **10 Employees** assigned to different departments with realistic names, emails, job titles, and salaries.

```java
@Component
public class DataInitializer implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        Department d1 = new Department("Engineering", "Software Engineering Division", "Building A, Floor 3");
        // ... 9 more departments
        departmentRepository.save(d1);

        employeeRepository.save(new Employee("Alice", "Johnson", "alice.johnson@company.com", 
                                              "Senior Software Engineer", 95000.00, d1));
        // ... 9 more employees
    }
}
```

---

### 3.3 Create Operation

**Employee Creation Flow:**
1. User navigates to `/employees/create`
2. `EmployeeController.showCreateForm()` returns the `employee-create.jsp` view with an empty `Employee` model and a list of departments
3. User fills in the form and selects a department from the dropdown
4. On submission, `EmployeeController.createEmployee()` validates the input, sets the department, and calls `EmployeeService.saveEmployee()`
5. If a `DataIntegrityViolationException` occurs (e.g., duplicate email), an error message is displayed on the form
6. On success, the user is redirected to `/employees` with a flash success message

**Department Creation:** follows the same pattern via `DepartmentController`.

**Exception Handling Code (Service Layer):**
```java
public Employee saveEmployee(Employee employee) {
    try {
        return employeeRepository.save(employee);
    } catch (DataIntegrityViolationException e) {
        throw new DataIntegrityViolationException(
            "An employee with the email '" + employee.getEmail() + "' already exists.");
    }
}
```

---

### 3.4 Read Operation

**List View:**
- The `EmployeeController.listEmployees()` method calls the custom inner join query `findAllEmployeesWithDepartments()` from the repository
- The result is bound to the JSP view using `model.addAttribute("employees", employees)`
- The JSP uses JSTL `<c:forEach>` to iterate and display each employee row with their department name

**Custom Inner Join Query (Repository Layer):**
```java
@Query("SELECT e FROM Employee e INNER JOIN e.department d")
List<Employee> findAllEmployeesWithDepartments();
```

This JPQL query performs an **INNER JOIN** between the `employees` and `departments` tables, ensuring only employees that have a valid department assignment are returned.

---

### 3.5 Update Operation

**Employee Update Flow:**
1. User clicks "Edit" on the employee list, which navigates to `/employees/update/{id}`
2. `EmployeeController.showUpdateForm()` fetches the employee by ID and pre-fills the form
3. The department dropdown pre-selects the employee's current department
4. On submission, `EmployeeController.updateEmployee()` validates and calls `EmployeeService.updateEmployee()`
5. The service finds the existing record, updates all fields, and saves

**Pre-selecting department in JSP:**
```jsp
<c:forEach var="dept" items="${departments}">
    <option value="${dept.id}" ${dept.id == employee.department.id ? 'selected' : ''}>
        ${dept.name}
    </option>
</c:forEach>
```

---

## 4. Testing

### 4.1 Unit Tests (EmployeeServiceTest)

Uses **JUnit 5** and **Mockito** to test the service layer in isolation. The repository is mocked with `@Mock`, and the service is injected with `@InjectMocks`.

| Test Case | Description |
|-----------|-------------|
| `testGetAllEmployees` | Verifies `findAll()` returns all employees |
| `testGetAllEmployeesWithDepartments` | Verifies the custom inner join query returns employees with department data |
| `testGetEmployeeById` | Verifies lookup by ID returns the correct employee |
| `testGetEmployeeByIdNotFound` | Verifies a `RuntimeException` is thrown for non-existent IDs |
| `testSaveEmployee` | Verifies a new employee is saved successfully |
| `testSaveEmployeeDuplicateEmail` | Verifies `DataIntegrityViolationException` is thrown for duplicate emails |
| `testUpdateEmployee` | Verifies an existing employee is updated correctly |
| `testGetEmployeesByDepartmentId` | Verifies department-filtered query works |

### 4.2 Repository Integration Tests (EmployeeRepositoryTest)

Uses **@DataJpaTest** with an embedded H2 database and `TestEntityManager` to test JPA queries.

| Test Case | Description |
|-----------|-------------|
| `testFindAllEmployeesWithDepartments` | Verifies the custom JPQL inner join query returns correct data |
| `testFindByDepartmentId` | Verifies filtering employees by department ID |
| `testFindByEmail` | Verifies finding an employee by email |
| `testFindByEmailNotFound` | Verifies `null` is returned for non-existent email |
| `testSaveAndFind` | Verifies save and retrieve cycle |
| `testInnerJoinExcludesOrphans` | Verifies inner join behavior matches expectations |

---

## 5. How to Run

```bash
# Clone the repository
git clone <GITHUB_URL>
cd spring-boot-employee-mgmt

# Run the application
mvn spring-boot:run

# Access the application
# Open: http://localhost:8080

# Run tests
mvn test
```

**Prerequisites:** Java 17+, Maven 3.6+

---

## 6. Challenges Faced and Solutions

### Challenge 1: JSP Configuration with Spring Boot 3
**Problem:** Spring Boot 3 uses Jakarta EE (not javax), so the traditional JSTL dependencies don't work.  
**Solution:** Used `jakarta.servlet.jsp.jstl-api` (3.0.0) and `org.glassfish.web:jakarta.servlet.jsp.jstl` (3.0.1) for Jakarta-compatible JSTL support.

### Challenge 2: Binding Department to Employee Form
**Problem:** The employee form needs to submit a `departmentId`, but the Employee entity has a `Department` object, not a raw ID.  
**Solution:** Passed `departmentId` as a separate `@RequestParam` in the controller, then looked up the `Department` entity in the service layer and set it on the `Employee` before saving.

### Challenge 3: Handling Integrity Violations Gracefully
**Problem:** Duplicate email or department name submissions caused ugly error pages.  
**Solution:** Wrapped `repository.save()` calls in try-catch blocks in the service layer, catching `DataIntegrityViolationException` and re-throwing with a user-friendly message. The controller catches this and adds it to the model for display on the form.

### Challenge 4: Pre-selecting Dropdown Values in Update Form
**Problem:** When editing an employee, the department dropdown needed to show the current department as selected.  
**Solution:** Used JSTL expression `${dept.id == employee.department.id ? 'selected' : ''}` in the `<option>` tag to conditionally add the `selected` attribute.

---

## 7. GitHub URL

> **GitHub Repository:** `https://github.com/<YOUR_USERNAME>/spring-boot-employee-mgmt`

*(Replace `<YOUR_USERNAME>` with your actual GitHub username after pushing the project.)*

---

## 8. Screenshots

*(Add screenshots of the running application here once deployed:)*

1. **Employee List Page** — Shows all employees with department info (inner join result)
2. **Add Employee Form** — Form with validation and department dropdown
3. **Update Employee Form** — Pre-filled form for editing
4. **Department List Page** — Shows all departments
5. **Error Handling** — Duplicate email error message on form
