package com.model.dao.imp;

import com.model.dao.EmployeeDao;
import com.model.entities.Department;
import com.model.entities.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class EmployeeJDBC implements EmployeeDao {

    private  Connection conn;

    public EmployeeJDBC (Connection conn){
        this.conn = conn;
    }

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
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = conn.prepareStatement(
                    "SELECT employee.*,department.Name as DepName "+
                    "FROM employee INNER JOIN department "+
                    "ON employee.DepartmentId = department.Id "+
                    "WHERE employee.Id = ?" );
            ps.setInt(1,id);
            rs = ps.executeQuery();
            if(rs.next()){
                Department department = new Department();
                department.setId(rs.getInt("DepartmentId"));
                department.setName(rs.getString("DepName"));

                Employee employee = new Employee();
                employee.setId(rs.getInt("Id"));
                employee.setName(rs.getString("Name"));
                employee.setEmail(rs.getString("Email"));
                employee.setBaseSalary(rs.getDouble("BaseSalary"));
                employee.setBirthDate(rs.getDate("BirthDate"));
                employee.setDepartment(department);
                return employee;

            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<Employee> findAll() {
        return List.of();
    }
}
