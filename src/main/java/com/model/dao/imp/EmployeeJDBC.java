package com.model.dao.imp;

import com.model.dao.EmployeeDao;
import com.model.entities.Employee;

import java.util.List;

public class EmployeeJDBC implements EmployeeDao {
    @Override
    public void insert(Employee dp) {

    }

    @Override
    public void update(Employee dp) {

    }

    @Override
    public void deleteById(Integer id) {

    }

    @Override
    public Employee findById(Integer id) {
        return null;
    }

    @Override
    public List<Employee> findAll() {
        return List.of();
    }
}
