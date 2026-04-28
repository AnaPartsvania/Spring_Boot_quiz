package com.quizz.ibsu.controllers;

import com.quizz.ibsu.entities.Department;
import com.quizz.ibsu.services.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/all")
    public List<Department> getAll() {
        return departmentService.getAll();
    }

    @GetMapping("/{id}")
    public Department getById(@PathVariable Long id) {
        return departmentService.getById(id);
    }

    @PostMapping("/add")
    public Department add(@RequestBody Department department) {
        return departmentService.saveDepartment(department);
    }

    @GetMapping("/with-employees")
    public List<Department> getDepartmentsWithEmployees() {
        return departmentService.getAllDepartmentsWithEmployees();
    }
}
