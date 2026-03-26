package com.cambridge.jdbcexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBCexampleclass {

    public static void main(String[] args) {

      //  String insertQuery = "INSERT INTO student(id, name, email) VALUES (?, ?, ?)";
    	String query="select * from student";
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs=null;

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentmanagement",
                    "root",
                    "1234"
            );

//            // Prepare Statement
//            ps = con.prepareStatement(insertQuery);
//
//            // First Record
//            ps.setInt(1, 420);
//            ps.setString(2, "Prajwal");
//            ps.setString(3, "prajwal420@gmail.com");
//            ps.addBatch();
//
//            // Second Record
//            ps.setInt(1, 480);
//            ps.setString(2, "Neha");
//            ps.setString(3, "neha12@gmail.com");
//            ps.addBatch();
//
//            // Execute Batch
//            int[] result = ps.executeBatch();
//
//            System.out.println("Number of rows inserted: " + result.length);
           ps=con.prepareStatement(query);
			 rs=ps.executeQuery();
			while(rs.next()) {
				int id=rs.getInt("id");
				String name=rs.getString("name");
				String email=rs.getString("email");
				System.out.println("Sid:"+id+" Name:"+name+" Email:"+email);
			}

        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("SQL Exception occurred");
            e.printStackTrace();

        } finally {
            // Close resources
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}