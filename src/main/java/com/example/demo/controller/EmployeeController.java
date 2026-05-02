package com.example.demo.controller;

import com.example.demo.entity.Department;
import com.example.demo.entity.Employee;
import com.example.demo.service.DepartmentService;
import com.example.demo.service.EmployeeService;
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
 * Spring MVC Controller for handling Employee-related HTTP requests.
 * Manages create, read, and update operations for employees.
 */
@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final DepartmentService departmentService;

    @Autowired
    public EmployeeController(EmployeeService employeeService, DepartmentService departmentService) {
        this.employeeService = employeeService;
        this.departmentService = departmentService;
    }

    /**
     * READ: Display a list of all employees using the custom inner join query.
     * URL: GET /employees
     */
    @GetMapping
    public String listEmployees(Model model) {
        List<Employee> employees = employeeService.getAllEmployeesWithDepartments();
        model.addAttribute("employees", employees);
        return "employee-list";
    }

    /**
     * CREATE: Show the form to add a new employee.
     * URL: GET /employees/create
     */
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "employee-create";
    }

    /**
     * CREATE: Handle the form submission to save a new employee.
     * URL: POST /employees/create
     * Handles DataIntegrityViolationException for duplicate emails.
     */
    @PostMapping("/create")
    public String createEmployee(@Valid @ModelAttribute("employee") Employee employee,
                                 BindingResult result,
                                 @RequestParam("departmentId") Long departmentId,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("departments", departmentService.getAllDepartments());
            return "employee-create";
        }

        try {
            Department department = departmentService.getDepartmentById(departmentId);
            employee.setDepartment(department);
            employeeService.saveEmployee(employee);
            redirectAttributes.addFlashAttribute("successMessage", "Employee created successfully!");
            return "redirect:/employees";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("departments", departmentService.getAllDepartments());
            return "employee-create";
        }
    }

    /**
     * UPDATE: Show the form to edit an existing employee.
     * URL: GET /employees/update/{id}
     */
    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        Employee employee = employeeService.getEmployeeById(id);
        model.addAttribute("employee", employee);
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "employee-update";
    }

    /**
     * UPDATE: Handle the form submission to update an existing employee.
     * URL: POST /employees/update/{id}
     */
    @PostMapping("/update/{id}")
    public String updateEmployee(@PathVariable("id") Long id,
                                 @Valid @ModelAttribute("employee") Employee employee,
                                 BindingResult result,
                                 @RequestParam("departmentId") Long departmentId,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("departments", departmentService.getAllDepartments());
            return "employee-update";
        }

        try {
            Department department = departmentService.getDepartmentById(departmentId);
            employee.setDepartment(department);
            employeeService.updateEmployee(id, employee);
            redirectAttributes.addFlashAttribute("successMessage", "Employee updated successfully!");
            return "redirect:/employees";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("departments", departmentService.getAllDepartments());
            return "employee-update";
        }
    }
}
