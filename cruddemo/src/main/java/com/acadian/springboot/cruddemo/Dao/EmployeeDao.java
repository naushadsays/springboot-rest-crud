package com.acadian.springboot.cruddemo.Dao;

import com.acadian.springboot.cruddemo.Entity.Employee;

import java.util.List;

public interface EmployeeDao {
    List<Employee> getAllEmployees();
    Employee getEmployeeById(int id);
    Employee save(Employee employee);
    void deleteById(int id);
}
