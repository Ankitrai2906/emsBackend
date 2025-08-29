package com.employeemanagement.emsproject.Service;

import java.util.*;

import com.employeemanagement.emsproject.Model.Employee;


public interface EmployeeService {
    public List<Employee> readEmployees();
    public String createNewEmployee(Employee entity);
    public String deleteEmployee(Long id);
    public String updateEmployee(Long id,Employee entity);
}
