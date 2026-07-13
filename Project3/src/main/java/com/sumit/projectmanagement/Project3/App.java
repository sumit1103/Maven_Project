package com.sumit.projectmanagement.Project3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/janbatch";
        String un = "root";
        String pwd = "1234";
        Scanner sc = new Scanner(System.in);

        Connection conn = null;

        String sql = "INSERT INTO studentresult VALUES(?,?,?,?,?,?)";

        PreparedStatement psmt = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver is loaded");

            conn = DriverManager.getConnection(url, un, pwd);
            System.out.println("Connection is established");

            psmt = conn.prepareStatement(sql);

            System.out.println("Enter the number of rows");
            int rows = sc.nextInt();

            for (int i = 1; i <= rows; i++) {

                System.out.println(
                        "Enter the student id, name, marks1, marks2, marks3 and marks4");

                int id = sc.nextInt();
                String name = sc.next();
                int m1 = sc.nextInt();
                int m2 = sc.nextInt();
                int m3 = sc.nextInt();
                int m4 = sc.nextInt();

                psmt.setInt(1, id);
                psmt.setString(2, name);
                psmt.setInt(3, m1);
                psmt.setInt(4, m2);
                psmt.setInt(5, m3);
                psmt.setInt(6, m4);

                psmt.addBatch();
            }

            int[] rs = psmt.executeBatch();

            for (int i = 0; i < rs.length; i++) {
                System.out.print(rs[i] + " ");
            }

            System.out.println("rows affected");

        } catch (Exception e) {
            e.printStackTrace();
        }

        finally {

            try {

                sc.close();
                conn.close();
                psmt.close();

            } catch (Exception e) {
                e.printStackTrace();
            }

            System.out.println("Connections closed");
        }
    }
}