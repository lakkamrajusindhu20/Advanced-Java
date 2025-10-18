package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable{

		static  final String driver_name="com.mysql.cj.jdbc.Driver";
		static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs_30";
	    static final String user_name="root";
		static final String password="root";
		public static void main(String[] args) {
			Connection connection=null;
			Statement statement=null;
			try {
				//1.
				Class.forName(driver_name);
				//2.
				connection=DriverManager.getConnection(jdbc_url,user_name,password);
				//3.
				statement =connection.createStatement();
				String sqlquery="Create table Employee("
				+"ENO int Auto_Increment primary key,"+"Ename varchar(100),"
						+" Esal decimal(10,2),"+"Eadd varchar(50)"+")" ;
				//4.
				statement.execute(sqlquery);
				System.out.println("Table created successfully");
				
			}catch(ClassNotFoundException e) {
				e.printStackTrace();
			}catch(SQLException e) {
				e.printStackTrace();
			}finally {
				if(statement!=null) {
					try {
						statement.close();
						
					}catch(SQLException e) {
						e.printStackTrace();
					}
				}
				if(connection!=null) {
					try {
						connection.close();
					}catch(SQLException e) {
						e.printStackTrace();
					}
				}
			}
			
			
		}
				

	}
