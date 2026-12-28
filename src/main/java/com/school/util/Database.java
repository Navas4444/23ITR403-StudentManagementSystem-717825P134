package com.school.util;

import java.sql.*;

public class Database {
    public static Connection open() throws SQLException {
        try { Class.forName("com.mysql.cj.jdbc.Driver"); }
        catch (ClassNotFoundException ex) { throw new SQLException(ex); }
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/school",
            System.getenv("DB_USER"), System.getenv("DB_PASSWORD"));
    }
}
