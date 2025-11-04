package com.Weeklytest.dao;

	import java.sql.Connection;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.sql.SQLException;
	import com.Weeklytest.bean.*;

	public class Pythondao {
		Connection con;
		PreparedStatement p;
		ResultSet result ;

		
		public Pythondao() {
			con=SqlConnInst.getInstance();
		}
		
		public ResultSet fatch(String uname) {
			System.out.print("hii"+uname);
			try {
				p = con.prepareStatement("select * from python where studentname=? ");
				p.setString(1, uname);
				
				result = p.executeQuery();
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.print("hii" + result);
			return result;
			
		}

}
