package com.codegnan.jdbcprograms;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class DeleteSingleRecordWithEndUsers {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs_30";
    static final String userName="root";
	static final String password="root";
	
	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_url,userName,password);
			Statement statement=connection.createStatement()){
			Scanner s=new Scanner(System.in);
			System.out.println("Delete the record based on Employee Number ");
			System.out.println("Enter Employee Number for deleteion: ");
			int eno=s.nextInt();
		    String Deletequery="Delete from employee where eno="+eno;
		    int rowsAffected=statement.executeUpdate(Deletequery);
			if(rowsAffected==1) {
				System.out.println("Record Deleted Successfully");
			}else {
				System.out.println("Failed to delete");
			}
			s.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
