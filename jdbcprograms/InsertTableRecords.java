package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertTableRecords {
	
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs_30";
    static final String userName="root";
	static final String password="root";

	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_url,userName,password);
				Statement statement=connection.createStatement()){
			Scanner s=new Scanner(System.in);
			System.out.println("Enter How Many records insert into table: ");
			int n=s.nextInt();
			for(int i=0;i<n;i++) {
				System.out.println("Enter Employee Number: ");
				int eno=s.nextInt();
				System.out.println("Enter Employee Name: ");
				String ename=s.next();
				System.out.println("Enter Employee Salary: ");
				double esal=s.nextDouble();
				System.out.println("Enter Employee Address: ");
				String eadd=s.next();
				String insertSql="insert into employee(eno,ename,esal,eadd)"
						+ "values("+eno+",'"+ename+"',"+esal+",'"+eadd+"')";
				int rowsAffected=statement.executeUpdate(insertSql);
				if(rowsAffected==1) {
					System.out.println("Record "+(i+1)+" inserted succesfully");
				}else {
					System.out.println("Failed to Insert record");
				}
			}
			s.close();	
		}catch(SQLException e) {
			e.printStackTrace();
		}
      
	}

}
