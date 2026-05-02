<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Employees - Employee Management System</title>
    <meta name="description" content="View all employees and their department assignments.">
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
        <div class="page-header">
            <h1>All Employees</h1>
            <a href="${pageContext.request.contextPath}/employees/create" class="btn btn-primary">&#10010; Add Employee</a>
        </div>

        <!-- Success Message -->
        <c:if test="${not empty successMessage}">
            <div class="alert alert-success">&#9989; ${successMessage}</div>
        </c:if>

        <!-- Employee Table -->
        <div class="card">
            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>First Name</th>
                            <th>Last Name</th>
                            <th>Email</th>
                            <th>Job Title</th>
                            <th>Salary</th>
                            <th>Department</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="emp" items="${employees}">
                            <tr>
                                <td>${emp.id}</td>
                                <td>${emp.firstName}</td>
                                <td>${emp.lastName}</td>
                                <td>${emp.email}</td>
                                <td>${emp.jobTitle}</td>
                                <td class="salary">$${emp.salary}</td>
                                <td><span class="badge">${emp.department.name}</span></td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/employees/update/${emp.id}" class="btn btn-warning btn-sm">&#9998; Edit</a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty employees}">
                            <tr>
                                <td colspan="8" style="text-align:center; padding:2rem; color:#94a3b8;">No employees found.</td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</body>
</html>
