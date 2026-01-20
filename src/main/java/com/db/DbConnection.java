package com.db;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DbConnection {

    private static Connection conn = null;

    public  static  Connection getConn(){
        if(conn == null){
            try {
                Properties prop = loadProprties();
                String urlDb = prop.getProperty("dburl");
                conn = DriverManager.getConnection(urlDb,prop);

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

        }
        return conn;
    }

    public static Properties loadProprties(){
        try {
            FileInputStream fs = new FileInputStream("db.properties");

            Properties prop = new Properties();

            prop.load(fs);

            return prop;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void closeConetion(){
        if (conn != null){
            try {
                conn.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }


}
