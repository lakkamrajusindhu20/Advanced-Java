package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteSingleRecord {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs_30";
    static final String userName="root";
	static final String password="root";

	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_url,userName,password);
			Statement statement=connection.createStatement()){
			System.out.println("Delete the record based on Employee Number ");
			String Deletequery="Delete from employee where eno=02";
			int rowsAffected=statement.executeUpdate(Deletequery);
			if(rowsAffected==1) {
				System.out.println("Record Deleted Successfully");
			}else {
				System.out.println("Failed to delete");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
