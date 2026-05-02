<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Update Department - Employee Management System</title>
    <meta name="description" content="Update an existing department.">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <!-- Navigation Bar -->
    <nav class="navbar">
        <a href="${pageContext.request.contextPath}/" class="navbar-brand">&#128188; Employee Management</a>
        <ul class="navbar-links">
            <li><a href="${pageContext.request.contextPath}/employees">Employees</a></li>
            <li><a href="${pageContext.request.contextPath}/departments" class="active">Departments</a></li>
        </ul>
    </nav>

    <!-- Main Content -->
    <div class="container">
        <div class="form-card">
            <h2>&#9998; Update Department</h2>

            <!-- Error Message -->
            <c:if test="${not empty errorMessage}">
                <div class="alert alert-danger">&#10060; ${errorMessage}</div>
            </c:if>

            <form:form action="${pageContext.request.contextPath}/departments/update/${department.id}" method="post" modelAttribute="department">

                <div class="form-group">
                    <label for="name">Department Name</label>
                    <form:input path="name" id="name" placeholder="e.g. Engineering" />
                    <form:errors path="name" cssClass="error" />
                </div>

                <div class="form-group">
                    <label for="description">Description</label>
                    <form:textarea path="description" id="description" rows="3" placeholder="Brief description of the department" />
                    <form:errors path="description" cssClass="error" />
                </div>

                <div class="form-group">
                    <label for="location">Location</label>
                    <form:input path="location" id="location" placeholder="e.g. Building A, Floor 3" />
                </div>

                <div class="form-actions">
                    <button type="submit" class="btn btn-success">&#10004; Update Department</button>
                    <a href="${pageContext.request.contextPath}/departments" class="btn btn-secondary">Cancel</a>
                </div>

            </form:form>
        </div>
    </div>
</body>
</html>
