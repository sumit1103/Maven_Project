package com.sumit.projectmanagement.Project2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/janbatch";
        String un = "root";
        String pwd = "1234";
        Scanner sc = new Scanner(System.in);
        Connection conn = null;
        String sql = "select * from studentresult where sid = ?";
        PreparedStatement psmt = null;
        ResultSet rs = null;
        try {
        	Class.forName("com.mysql.cj.jdbc.Driver");
        	conn = DriverManager.getConnection(url, un, pwd);
        	psmt = conn.prepareStatement(sql);
        	System.out.println("enter the id of the Student");
        	int id = sc.nextInt();
        	psmt.setInt(1, id);
        	rs = psmt.executeQuery();
        	while(rs.next()) {
        		int m1 = rs.getInt(3);
        		int m2 = rs.getInt(4);
        		int m3 = rs.getInt(5);
        		int m4 = rs.getInt(6);
        		int total = m1 + m2 + m3 + m4;
        		float avg = (float) total/400;
        		float percentage = avg * 100;
        		System.out.println(id+" "+rs.getString(2)+" "+m1+" "+m2+" "+m3+" "+m4+" "+percentage+"%");
        	}
        	
        }
        catch(Exception e) {
        	e.printStackTrace();
        }
        finally {

            try {

                sc.close();
                conn.close();
                psmt.close();
                rs.close();

            }

            catch (Exception e) {
                e.printStackTrace();
            }
        }        
    }
}
