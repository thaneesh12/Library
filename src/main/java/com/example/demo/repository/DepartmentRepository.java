package com.example.demo.repository;

import com.example.demo.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Department entity.
 * Extends JpaRepository to provide standard CRUD operations.
 */
@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    /**
     * Find a department by its name.
     *
     * @param name the department name
     * @return an Optional containing the department if found
     */
    Optional<Department> findByName(String name);
}
