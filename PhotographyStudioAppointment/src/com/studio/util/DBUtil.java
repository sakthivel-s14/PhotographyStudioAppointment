package com.studio.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    public static Connection getDBConnection() throws Exception {

        System.out.println("Loading Oracle Driver...");
        Class.forName("oracle.jdbc.OracleDriver");

        System.out.println("Connecting to Oracle...");
        Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE",
                "SYSTEM",
                "SAKTHI14"
        );

        con.setAutoCommit(false);
        System.out.println("DB CONNECTED SUCCESSFULLY");

        return con;
    }
}
