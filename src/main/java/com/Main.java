package com;

import com.model.dao.DaoFactory;
import com.model.dao.EmployeeDao;
import com.model.entities.Department;
import com.model.entities.Employee;

import java.util.Date;
import java.util.List;

public class Main {
    static void main() {

        IO.println("======== TEST 1: Employee findById");
        EmployeeDao employeeDao = DaoFactory.createEmployeerDao();
        Employee employee = employeeDao.findById(3);
        IO.println(employee);

        IO.println("======== TEST 2: Employee findByDepartment");
        Department department = new Department(2,null);
        List<Employee> list = employeeDao.findByDepartment(department);
        for(Employee ep:list){
            IO.println(ep);
        }

        IO.println("======== TEST 3: Employee findAll =============");
        list = employeeDao.findAll();
        for(Employee ep:list){
            IO.println(ep);
        }
        IO.println("======== TEST 4: Employee insert ===========");
        Employee newEmployee = new Employee(null, "Greg","greg@gmail.com", new Date(),4000.0,department);
        employeeDao.insert(newEmployee);
        IO.println("Inserted! New id = "+ newEmployee.getId());

        IO.println("======== TEST 5: Employee Update ===========");
        employee = employeeDao.findById(1);
        employee.setName("Marta");
        employeeDao.update(employee);
        IO.println("Update Completed");

        IO.println("======== TEST 6: Employee delete ===========");
        employeeDao.deleteById(10);
        IO.println("Delete Completed");
    }
}
