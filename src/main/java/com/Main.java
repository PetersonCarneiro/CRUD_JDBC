package com;

import com.model.dao.DaoFactory;
import com.model.dao.EmployeeDao;
import com.model.entities.Department;
import com.model.entities.Employee;

import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Department dp = new Department(1,"Books");

        Employee ep = new Employee(1,"João","j@gmail.com", new Date(), 1500.0,dp);

        EmployeeDao employeeDao = DaoFactory.createEmployeerDao();

        IO.println(ep);

    }
}
