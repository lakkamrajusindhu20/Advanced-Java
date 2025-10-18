package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class UpdateMultipleRecordWithEndUser {
	static final String jdbc_url="jdbc:mysql://localhost:3306/jfs_30";
    static final String userName="root";
    static final String password="root";
	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_url,userName,password);
			Statement statement=connection.createStatement()){
			Scanner s=new Scanner(System.in);
			System.out.println("Update the records based on Employee Number ");
			System.out.println("Enter How many records to update: ");
			int numbertoupdate=s.nextInt();
			for(int i=0;i<numbertoupdate;i++) {
				System.out.println("Enter Employee number where update require ");
				int eno=s.nextInt();
				System.out.println("Enter Which column is updated(ename/esal/eadd): ");
				String choice=s.next();
				String updatequery;
				int rowsAffected;
				switch(choice) {
				   case "ename":
					   System.out.println("Enter new Employee name for update: ");
					   String ename=s.next();
					   updatequery="update employee set ename="+ename+"where eno="+eno;
					   rowsAffected=statement.executeUpdate(updatequery);
					   if(rowsAffected==1) {
							System.out.println("Record updated Successfully");
						}else {
							System.out.println("Failed to update");
						}
					   break;
				   case "esal":
					   System.out.println("Enter new Employee Salary for update: ");
					   double esal=s.nextDouble();
					   updatequery="update employee set esal="+esal+"where eno="+eno;
					   rowsAffected=statement.executeUpdate(updatequery);
					   if(rowsAffected==1) {
							System.out.println("Record updated Successfully");
						}else {
							System.out.println("Failed to update");
						}
					   break;
				   case "eadd":
					   System.out.println("Enter new Employee address for update: ");
					   String eadd=s.next();
					   updatequery="update employee set eadd="+eadd+"where eno="+eno;
					   rowsAffected=statement.executeUpdate(updatequery);
					   if(rowsAffected==1) {
							System.out.println("Record updated Successfully");
						}else {
							System.out.println("Failed to update");
						}
					   break;	   
				}
			}
		s.close();	
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
