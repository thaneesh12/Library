# Employee Management System - Spring Boot Application

A Spring Boot MVC application managing Department and Employee entities with Create, Read, and Update operations.

## Tech Stack
- Spring Boot 3.2.5
- Spring Data JPA
- JSP + JSTL (View Layer)
- H2 Database (In-Memory)
- JUnit 5 + Mockito (Testing)
- Maven (Build)

## How to Run

```bash
# Prerequisites: Java 17+, Maven 3.6+

# Run the application
mvn spring-boot:run

# Access at http://localhost:8080

# Run tests
mvn test
```

## Features
- **Create:** Add new employees and departments via web forms
- **Read:** View all records with inner join query (employees + departments)
- **Update:** Edit existing records with pre-populated forms
- **Validation:** Form validation with error messages
- **Exception Handling:** Graceful handling of duplicate email/name violations
