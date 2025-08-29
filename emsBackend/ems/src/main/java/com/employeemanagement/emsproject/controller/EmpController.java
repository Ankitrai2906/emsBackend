package com.employeemanagement.emsproject.controller;

import java.util.*;
import org.springframework.web.bind.annotation.RestController;

import com.employeemanagement.emsproject.Model.Employee;
import com.employeemanagement.emsproject.Service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;





@RestController
@CrossOrigin(origins="http://localhost:5173")
public class EmpController {
    //List<Employee> employee=new ArrayList<>();

    //dependency Injection
    @Autowired
    EmployeeService employeeService;

    @GetMapping("employee")
    public List<Employee> getAllEmployees() {
        return employeeService.readEmployees();
    }

    @PostMapping("employee")
    public String createEmployee(@RequestBody Employee entity) {
        return (employeeService.createNewEmployee(entity));
        
    }

    @DeleteMapping("employee/{id}")
    public String deleteEmployee(@PathVariable Long id)
    {
        String res=employeeService.deleteEmployee(id);
        return res;
    }

    @PutMapping("employee/{id}")
    public String updateEmployee(@PathVariable Long id, @RequestBody Employee entity) {
        //TODO: process PUT request
        
        return employeeService.updateEmployee(id,entity);
    }
    
    
}
