package com.quizz.ibsu.services;

import com.quizz.ibsu.dto.EmployeeSummary;
import com.quizz.ibsu.entities.Department;
import com.quizz.ibsu.entities.Employee;
import com.quizz.ibsu.repositories.DepartmentRepository;
import com.quizz.ibsu.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    public Employee getById(Long id) {
        return employeeRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found"));
    }

    public List<EmployeeSummary> getAllEmployeeSummary() {
        return employeeRepository.findAllProjectedBy();
    }

    public Employee saveEmployee(Employee employee, long departmentId) {
        Department department = departmentRepository.findById(departmentId).
                orElseThrow(() -> new RuntimeException("Department not found"));

        employee.setDepartment(department);
        return employeeRepository.save(employee);
    }
}
