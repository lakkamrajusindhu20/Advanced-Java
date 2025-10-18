package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateSingleRecord {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs_30";
    static final String userName="root";
	static final String password="root";

	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_url,userName,password);
			Statement statement=connection.createStatement()){
			System.out.println("Update the record based on Employee Number ");
			String updatequery="update employee set ename='chinna' where eno=06";
			int rowsAffected=statement.executeUpdate(updatequery);
			if(rowsAffected==1) {
				System.out.println("Record updated Successfully");
			}else {
				System.out.println("Failed to update");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}

}

