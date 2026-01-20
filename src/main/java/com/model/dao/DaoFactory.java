package com.model.dao;

import com.model.dao.imp.EmployeeJDBC;

public class DaoFactory {

    public static EmployeeDao createEmployeerDao(){
        return new EmployeeJDBC();
    }
}
