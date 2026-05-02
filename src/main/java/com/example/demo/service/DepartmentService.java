package com.example.demo.service;

import com.example.demo.entity.Department;
import com.example.demo.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for managing Department business logic.
 * Acts as an intermediary between the controller and repository layers.
 */
@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Autowired
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    /**
     * Retrieve all departments.
     *
     * @return list of all departments
     */
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    /**
     * Retrieve a department by its ID.
     *
     * @param id the department ID
     * @return the department if found
     * @throws RuntimeException if department not found
     */
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }

    /**
     * Save a new department to the database.
     * Handles DataIntegrityViolationException for duplicate names.
     *
     * @param department the department to save
     * @return the saved department
     * @throws DataIntegrityViolationException if a department with the same name already exists
     */
    public Department saveDepartment(Department department) {
        try {
            return departmentRepository.save(department);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException(
                    "A department with the name '" + department.getName() + "' already exists.");
        }
    }

    /**
     * Update an existing department.
     *
     * @param id         the ID of the department to update
     * @param department the updated department data
     * @return the updated department
     */
    public Department updateDepartment(Long id, Department department) {
        Department existing = getDepartmentById(id);
        existing.setName(department.getName());
        existing.setDescription(department.getDescription());
        existing.setLocation(department.getLocation());
        try {
            return departmentRepository.save(existing);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException(
                    "A department with the name '" + department.getName() + "' already exists.");
        }
    }
}
