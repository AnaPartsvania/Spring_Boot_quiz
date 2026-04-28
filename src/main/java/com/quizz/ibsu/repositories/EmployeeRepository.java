package com.quizz.ibsu.repositories;

import com.quizz.ibsu.dto.EmployeeSummary;
import com.quizz.ibsu.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<EmployeeSummary> findAllProjectedBy();
}
