package com.project.employee_managment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.employee_managment.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Long>{
    
}
