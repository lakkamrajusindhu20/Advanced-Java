package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DropTable {
	
	static final String jdbc_url="jdbc:mysql://localhost:3306/jfs_30";
	static final String userName="root";
	static final String password="root";

	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_url,userName,password);
				Statement statement=connection.createStatement()) {
			String sql="Drop table if exists Employee";
			statement.executeUpdate(sql);
			System.out.println("Table deleted successfully");
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
