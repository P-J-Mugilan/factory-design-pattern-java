package com.onrender.pjmugilan.singleton.without;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * without singleton
 * Database d1 = new Database();
 * Database d2 = new Database();
 * Database d3 = new Database();
 *
 * three objects are created
 */
public class Database {

    Connection connection;

    void DatabaseConnection() {
        try {
            connection = DriverManager.getConnection("null","null","null");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
