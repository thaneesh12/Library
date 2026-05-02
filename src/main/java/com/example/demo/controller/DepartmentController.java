package com.example.demo.controller;

import com.example.demo.entity.Department;
import com.example.demo.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Spring MVC Controller for handling Department-related HTTP requests.
 * Manages create, read, and update operations for departments.
 */
@Controller
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    @Autowired
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    /**
     * READ: Display a list of all departments.
     * URL: GET /departments
     */
    @GetMapping
    public String listDepartments(Model model) {
        List<Department> departments = departmentService.getAllDepartments();
        model.addAttribute("departments", departments);
        return "dept-list";
    }

    /**
     * CREATE: Show the form to add a new department.
     * URL: GET /departments/create
     */
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("department", new Department());
        return "dept-create";
    }

    /**
     * CREATE: Handle the form submission to save a new department.
     * URL: POST /departments/create
     */
    @PostMapping("/create")
    public String createDepartment(@Valid @ModelAttribute("department") Department department,
                                   BindingResult result,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "dept-create";
        }

        try {
            departmentService.saveDepartment(department);
            redirectAttributes.addFlashAttribute("successMessage", "Department created successfully!");
            return "redirect:/departments";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "dept-create";
        }
    }

    /**
     * UPDATE: Show the form to edit an existing department.
     * URL: GET /departments/update/{id}
     */
    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        Department department = departmentService.getDepartmentById(id);
        model.addAttribute("department", department);
        return "dept-update";
    }

    /**
     * UPDATE: Handle the form submission to update an existing department.
     * URL: POST /departments/update/{id}
     */
    @PostMapping("/update/{id}")
    public String updateDepartment(@PathVariable("id") Long id,
                                   @Valid @ModelAttribute("department") Department department,
                                   BindingResult result,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "dept-update";
        }

        try {
            departmentService.updateDepartment(id, department);
            redirectAttributes.addFlashAttribute("successMessage", "Department updated successfully!");
            return "redirect:/departments";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "dept-update";
        }
    }
}
