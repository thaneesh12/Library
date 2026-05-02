<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Update Employee - Employee Management System</title>
    <meta name="description" content="Update an existing employee record.">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <!-- Navigation Bar -->
    <nav class="navbar">
        <a href="${pageContext.request.contextPath}/" class="navbar-brand">&#128188; Employee Management</a>
        <ul class="navbar-links">
            <li><a href="${pageContext.request.contextPath}/employees" class="active">Employees</a></li>
            <li><a href="${pageContext.request.contextPath}/departments">Departments</a></li>
        </ul>
    </nav>

    <!-- Main Content -->
    <div class="container">
        <div class="form-card">
            <h2>&#9998; Update Employee</h2>

            <!-- Error Message -->
            <c:if test="${not empty errorMessage}">
                <div class="alert alert-danger">&#10060; ${errorMessage}</div>
            </c:if>

            <form:form action="${pageContext.request.contextPath}/employees/update/${employee.id}" method="post" modelAttribute="employee">

                <div class="form-group">
                    <label for="firstName">First Name</label>
                    <form:input path="firstName" id="firstName" placeholder="Enter first name" />
                    <form:errors path="firstName" cssClass="error" />
                </div>

                <div class="form-group">
                    <label for="lastName">Last Name</label>
                    <form:input path="lastName" id="lastName" placeholder="Enter last name" />
                    <form:errors path="lastName" cssClass="error" />
                </div>

                <div class="form-group">
                    <label for="email">Email Address</label>
                    <form:input path="email" id="email" type="email" placeholder="e.g. john@company.com" />
                    <form:errors path="email" cssClass="error" />
                </div>

                <div class="form-group">
                    <label for="jobTitle">Job Title</label>
                    <form:input path="jobTitle" id="jobTitle" placeholder="e.g. Software Engineer" />
                </div>

                <div class="form-group">
                    <label for="salary">Salary</label>
                    <form:input path="salary" id="salary" type="number" step="0.01" placeholder="e.g. 75000.00" />
                </div>

                <div class="form-group">
                    <label for="departmentId">Department</label>
                    <select name="departmentId" id="departmentId" required>
                        <option value="">-- Select Department --</option>
                        <c:forEach var="dept" items="${departments}">
                            <option value="${dept.id}" ${dept.id == employee.department.id ? 'selected' : ''}>${dept.name}</option>
                        </c:forEach>
                    </select>
                </div>

                <div class="form-actions">
                    <button type="submit" class="btn btn-success">&#10004; Update Employee</button>
                    <a href="${pageContext.request.contextPath}/employees" class="btn btn-secondary">Cancel</a>
                </div>

            </form:form>
        </div>
    </div>
</body>
</html>
