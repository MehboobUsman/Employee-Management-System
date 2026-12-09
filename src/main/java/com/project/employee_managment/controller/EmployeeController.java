package com.project.employee_managment.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.project.employee_managment.model.Employee;
import com.project.employee_managment.service.EmployeeService;
@RestController
@RequestMapping ("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;
    public  EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    //Create employee
    @PostMapping 
    public Employee addEmployee(@RequestBody Employee employee){
        return employeeService.addEmployee(employee);
    }
    @GetMapping 
    public List<Employee> getAllEmployee(){
        return  employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable long id){
        return employeeService.getEmployeeById(id);
    }

    @PutMapping ("/{id}")
    public Employee updatEmployee(@PathVariable long id, @RequestBody Employee employee){
        return employeeService.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable long id){
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }
}
