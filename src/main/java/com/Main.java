package com;

import com.model.dao.DaoFactory;
import com.model.dao.EmployeeDao;
import com.model.entities.Employee;

import java.util.Date;

public class Main {
    static void main() {


        EmployeeDao employeeDao = DaoFactory.createEmployeerDao();

        Employee employee = employeeDao.findById(3);

        IO.println(employee);

    }
}
