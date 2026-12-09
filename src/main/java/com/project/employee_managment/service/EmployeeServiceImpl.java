package com.project.employee_managment.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.project.employee_managment.model.Employee;
import com.project.employee_managment.repository.EmployeeRepository;

@Service 
public class EmployeeServiceImpl implements EmployeeService{
    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    //Create employee
    @Override
    public Employee addEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    //Read all employees
    @Override
    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    //Read employee by ID
    @Override 
    public  Employee getEmployeeById(long id){
        return employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee not found with Id: " + id));
    }

    //Update employee
    @Override 
    public Employee updateEmployee(long id, Employee employee){
       Employee existingEmployee = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee not found with Id: " + id));
        existingEmployee.setFirstname(employee.getFirstname());
        existingEmployee.setLastname(employee.getLastname());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setPhone(employee.getPhone());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setDesignation(employee.getDesignation());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setJoiningDate(employee.getJoiningDate());

        return employeeRepository.save(existingEmployee);
      
        
    }

    //Delete employee
    @Override
    public void deleteEmployee(long id){
        Employee employee = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee not found with ID: " +id));

        employeeRepository.delete(employee);
    }

}
