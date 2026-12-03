package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class MySqlJavaStatementDemoOne {

	public static void main(String[] args) {
		try {
			// Load and register mysql driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// establish connection
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/luminar_september", "root", "mysql");

//-------------- to fetch all the data from DB  READ ---------------------------
			Statement stmt = conn.createStatement();

			// execute query - rs virtual table to store the result of execute query
//			ResultSet rs = stmt.executeQuery("select * from students");
//			
//			// to fetch each row column
//			while(rs.next()) {
//				System.out.println(
//						rs.getInt(1)+" "+
//				        rs.getString(2)+" "+
//						rs.getInt(3)+" "+
//						rs.getDouble(4)+" "+
//				        rs.getString(5));
//			}
			
// ------------------------TO ADD DATA TO THE DB CREATE------------------------

			String sql = "INSERT INTO students VALUES (8,'Harsha',17,7.4,'Active'),(7,'Bibin',18,9.4,'InActive')";
			int rows = stmt.executeUpdate(sql);
			System.out.println("Rows Added " + rows);
			
			// rs.close();
			stmt.close();
			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
