package com.project.employee_managment.service;

import java.util.List;

import com.project.employee_managment.model.Employee;

public interface EmployeeService {
    //Create employee
    Employee addEmployee(Employee employee);

    //Read employee
    List<Employee> getAllEmployees();

    Employee getEmployeeById(long id);

    //Update employee
    Employee updateEmployee(long id, Employee employee);

    //Delete employee
    void deleteEmployee(long id);

   
}
