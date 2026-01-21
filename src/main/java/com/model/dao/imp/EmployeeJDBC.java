package com.model.dao.imp;

import com.model.dao.EmployeeDao;
import com.model.entities.Department;
import com.model.entities.Employee;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeJDBC implements EmployeeDao {

    private  Connection conn;

    public EmployeeJDBC (Connection conn){
        this.conn = conn;
    }

    @Override
    public void insert(Employee emp) {
        PreparedStatement st = null;
        try{
            st = conn.prepareStatement(
                    "INSERT INTO employee " +
                            "(Name, Email, BirthDate, BaseSalary, DepartmentId) " +
                            "VALUES  " +
                            "(?, ?, ?, ?, ?)",
            Statement.RETURN_GENERATED_KEYS);


            st.setString(1, emp.getName());
            st.setString(2,emp.getEmail());
            st.setDate(3,new Date(emp.getBirthDate().getTime()));
            st.setDouble(4,emp.getBaseSalary());
            st.setInt(5,emp.getDepartment().getId());

            int rowsAffected = st.executeUpdate();

            if(rowsAffected > 0){
                ResultSet rs = st.getGeneratedKeys();
                if(rs.next()){
                    int id = rs.getInt(1);
                    emp.setId(id);
                }
            }else{
                throw new RuntimeException("Unexpected error! No rows affected");
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Employee emp) {
        PreparedStatement st = null;
        try{
            st = conn.prepareStatement(
                    "UPDATE employee "+
                    "SET Name = ?, Email = ?, BirthDate = ?, BaseSalary = ?, DepartmentId = ? "+
                            "WHERE Id = ?");


            st.setString(1, emp.getName());
            st.setString(2,emp.getEmail());
            st.setDate(3,new Date(emp.getBirthDate().getTime()));
            st.setDouble(4,emp.getBaseSalary());
            st.setInt(5,emp.getDepartment().getId());
            st.setInt(6,emp.getId());

            st.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(Integer id) {
    PreparedStatement st = null;
        try{
            st = conn.prepareStatement("DELETE FROM employee WHERE Id = ? ");

            st.setInt(1,id);
            st.executeUpdate();
        }catch (SQLException e ){
            throw new RuntimeException("No Deleted");
        }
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
                Department department = instantiateDepartment(rs);

                Employee employee = instantiateEmployee(rs, department);
                return employee;

            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private Employee instantiateEmployee(ResultSet rs, Department department) throws SQLException {
        Employee employee = new Employee();
        employee.setId(rs.getInt("Id"));
        employee.setName(rs.getString("Name"));
        employee.setEmail(rs.getString("Email"));
        employee.setBaseSalary(rs.getDouble("BaseSalary"));
        employee.setBirthDate(rs.getDate("BirthDate"));
        employee.setDepartment(department);
        return  employee;
    }

    private Department instantiateDepartment(ResultSet rs) throws SQLException {
        Department department = new Department();
        department.setId(rs.getInt("DepartmentId"));
        department.setName(rs.getString("DepName"));
        return  department;
    }

    @Override
    public List<Employee> findAll() {
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = conn.prepareStatement(
                    "SELECT employee.*,department.Name as DepName  " +
                            "FROM employee INNER JOIN department " +
                            "ON employee.DepartmentId = department.Id " +
                            "ORDER BY Name" );

            rs = ps.executeQuery();

            List<Employee> list = new ArrayList<>();
            Map<Integer,Department> map = new HashMap<>();

            while(rs.next()){
                Department department = map.get(rs.getInt("DepartmentId"));
                if(department == null){
                    department = instantiateDepartment(rs);
                    map.put(rs.getInt("DepartmentId"),department);
                }
                Employee employee = instantiateEmployee(rs, department);
                list.add(employee);

            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Employee> findByDepartment(Department depart) {
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = conn.prepareStatement(
                    "SELECT employee.*,department.Name as DepName  " +
                            "FROM employee INNER JOIN department " +
                            "ON employee.DepartmentId = department.Id " +
                            "WHERE DepartmentId = ? " +
                            "ORDER BY Name" );
            ps.setInt(1,depart.getId());
            rs = ps.executeQuery();

            List<Employee> list = new ArrayList<>();
            Map<Integer,Department> map = new HashMap<>();

            while(rs.next()){
                Department department = map.get(rs.getInt("DepartmentId"));
                if(department == null){
                    department = instantiateDepartment(rs);
                    map.put(rs.getInt("DepartmentId"),department);
                }
                Employee employee = instantiateEmployee(rs, department);
                list.add(employee);

            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
