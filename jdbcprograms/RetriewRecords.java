package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class RetriewRecords {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs_30";
    static final String userName="root";
	static final String password="root";

	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_url,userName,password);
				Statement statement=connection.createStatement()){
			String selectQuery="select * from Employee";
			ResultSet rs=statement.executeQuery(selectQuery);
			System.out.println("ENO\tENAME\t\tESAL\t\tEADD");
			System.out.println("===========================================================");
			while(rs.next()) {
				int eno=rs.getInt(1);
				String ename=rs.getString(2);
				double esal=rs.getDouble(3);
				String eadd=rs.getString(4);
				System.out.println(eno+"\t"+ename+"\t\t"+esal+"\t\t"+eadd);
			}
		
	}catch(SQLException e) {
		e.printStackTrace();
	}

}
}