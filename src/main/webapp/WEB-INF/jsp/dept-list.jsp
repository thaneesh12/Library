<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Departments - Employee Management System</title>
    <meta name="description" content="View all departments in the organization.">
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
        <div class="page-header">
            <h1>All Departments</h1>
            <a href="${pageContext.request.contextPath}/departments/create" class="btn btn-primary">&#10010; Add Department</a>
        </div>

        <!-- Success Message -->
        <c:if test="${not empty successMessage}">
            <div class="alert alert-success">&#9989; ${successMessage}</div>
        </c:if>

        <!-- Department Table -->
        <div class="card">
            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Description</th>
                            <th>Location</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="dept" items="${departments}">
                            <tr>
                                <td>${dept.id}</td>
                                <td><strong>${dept.name}</strong></td>
                                <td>${dept.description}</td>
                                <td>${dept.location}</td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/departments/update/${dept.id}" class="btn btn-warning btn-sm">&#9998; Edit</a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty departments}">
                            <tr>
                                <td colspan="5" style="text-align:center; padding:2rem; color:#94a3b8;">No departments found.</td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</body>
</html>
