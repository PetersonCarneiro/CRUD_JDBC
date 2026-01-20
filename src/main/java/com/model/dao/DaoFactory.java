package com.model.dao;

import com.db.DbConnection;
import com.model.dao.imp.EmployeeJDBC;

public class DaoFactory {

    public static EmployeeDao createEmployeerDao(){
        return new EmployeeJDBC(DbConnection.getConn());
    }
}
