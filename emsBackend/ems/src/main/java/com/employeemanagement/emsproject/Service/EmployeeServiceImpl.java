package com.employeemanagement.emsproject.Service;

import java.util.*;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employeemanagement.emsproject.Dao.EmployeeEntity;
import com.employeemanagement.emsproject.Dao.EmployeeRepository;
import com.employeemanagement.emsproject.Model.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Override
    public List<Employee> readEmployees() {
        List<EmployeeEntity> allEmployees = employeeRepository.findAll();
        List<Employee> employees = new ArrayList<>();
        for (EmployeeEntity it : allEmployees) {
            Employee employee = new Employee();
            employee.setId(it.getId());
            employee.setEmail(it.getEmail());
            employee.setName(it.getName());
            employee.setPhone(it.getPhone());
            employees.add(employee);
        }
        return employees;
    }

    @Override
    public String createNewEmployee(Employee entity) {
        EmployeeEntity employeeEntity = new EmployeeEntity();
        BeanUtils.copyProperties(entity, employeeEntity);
        employeeRepository.save(employeeEntity);
        return ("Saved Successfully");
    }

    @Override
    public String deleteEmployee(Long id) {
        EmployeeEntity employeeEntity = employeeRepository.findById(id).get();
        employeeRepository.delete(employeeEntity);
        return "Deleted Successfully";
    }

    @Override
    public String updateEmployee(Long id, Employee entity) {
        EmployeeEntity employeeEntity = employeeRepository.findById(id).get();
        if (entity.getEmail() != "") {
            employeeEntity.setEmail(entity.getEmail());
        }
        if (entity.getName() != "") {
            employeeEntity.setName(entity.getName());
        }
        if (entity.getPhone() != "") {
            employeeEntity.setPhone(entity.getPhone());
        }
        employeeRepository.save(employeeEntity);
        return "Saved Successfully";
    }

}
