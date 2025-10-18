package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class DeleteMultipleRowsWithEndUser {

	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs_30";
    static final String userName="root";
	static final String password="root";
	
	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_url,userName,password);
			Statement statement=connection.createStatement()){
			Scanner s=new Scanner(System.in);
			System.out.println("Delete the records based on Employee Number ");
			System.out.println("Enter how many records to delete: ");
			int numbertodelete=s.nextInt();
			for(int i=0;i<numbertodelete;i++) {
				System.out.println("Enter Employee Number for deleteion: ");
				int eno=s.nextInt();
				String Deletequery="Delete from employee where eno="+eno;
				int rowsAffected=statement.executeUpdate(Deletequery);
				if(rowsAffected==1) {
					System.out.println("Record "+(i+1)+" Deleted Successfully");
				}else {
					System.out.println("Failed to delete");
				}
			}
			s.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}
}	


	


