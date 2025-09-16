/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lms1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Deshan
 */
public class connection{
        Connection connection;
        Statement s;
        connection(){
        try {
                connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms1", "root", "");
                s=connection.createStatement();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
