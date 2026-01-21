package com.model.dao;

import com.model.entities.Department;
import com.model.entities.Employee;

import java.util.List;

public interface EmployeeDao {
    void insert(Employee dp);
    void update(Employee dp);
    void deleteById(Integer id);
    Employee findById(Integer id);
    List<Employee> findAll();
    List<Employee> findByDepartment(Department department);
}
