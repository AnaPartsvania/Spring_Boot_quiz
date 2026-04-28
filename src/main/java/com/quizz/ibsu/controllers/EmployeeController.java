package com.quizz.ibsu.controllers;

import com.quizz.ibsu.dto.EmployeeSummary;
import com.quizz.ibsu.entities.Employee;
import com.quizz.ibsu.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/all")
    public List<Employee> getAllEmployees() {
        return employeeService.getAll();
    }
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.getById(id);
    }

    @GetMapping("/summery")
    public List<EmployeeSummary> getSummeryEmployees() {
        return employeeService.getAllEmployeeSummary();
    }

    @PostMapping("/department/{departmentId}")
    public Employee createEmployee(@RequestBody Employee employee, @PathVariable Long departmentId) {
        return employeeService.saveEmployee(employee, departmentId);
    }

}
