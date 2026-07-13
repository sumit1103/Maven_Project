package com.sumit.projectmanagement.Project1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class App {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/janbatch";
        String un = "root";
        String pwd = "1234";  
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        String sql = "SELECT * FROM batches";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(url, un, pwd);

            stmt = conn.createStatement();

            rs = stmt.executeQuery(sql);

            while(rs.next()) {
            	System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
