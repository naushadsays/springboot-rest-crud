package com.acadian.springboot.cruddemo.Dao;

import com.acadian.springboot.cruddemo.Entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDaoImpl implements EmployeeDao{

    private EntityManager entityManager;

    @Autowired
    public EmployeeDaoImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Employee> getAllEmployees() {
        //craete query
        TypedQuery<Employee> typedQuery= entityManager.createQuery("from Employee",Employee.class);

        //get list of employees
        List<Employee> employeeList= typedQuery.getResultList();
        //return the list

        return employeeList;
    }

    @Override
    public Employee getEmployeeById(int id) {
        return entityManager.find(Employee.class,id);
    }

    @Override
    public Employee save(Employee employee) {
        return entityManager.merge(employee);
    }

    @Override
    public void deleteById(int id) {
        Employee employee=entityManager.find(Employee.class,id);
        entityManager.remove(employee);

    }
}
