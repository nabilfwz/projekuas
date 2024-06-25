/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import java.util.Arrays;

/**
 *
 * @author Nabel
 */
public class db {

    public static Connection mycon() {
        Connection con = null;

        try {
            Class.forName("org.sqlite.JDBC");
            con = DriverManager.getConnection("jdbc:sqlite:src/project_pbo.db");
            return con;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println(e);
            return null;
        }

    }
}
