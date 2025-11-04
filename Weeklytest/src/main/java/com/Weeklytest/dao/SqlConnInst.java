package com.Weeklytest.dao;
import java.sql.*;
import java.sql.DriverManager;

public class SqlConnInst {
	private static SqlConnInst sql = new SqlConnInst(); // limited it to this class
	Connection con;  // SQL predefined Inter/class
	
	private SqlConnInst() {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/project","root", "root");
			System.out.println("✅ Connected to database successfully.");
		} catch (Exception e) {
			System.out.println("❌ Failed to connect to database.");
			e.printStackTrace();
			throw new RuntimeException("Database connection failed!", e);
		}
		
	}
	
	public static Connection getInstance() {
		return sql.con;
		
	}
	public static void main(String[] args) {
		System.out.println(SqlConnInst.getInstance());
		
	}
}
		