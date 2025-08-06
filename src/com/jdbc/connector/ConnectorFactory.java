package com.jdbc.connector;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectorFactory {

	static String url = "jdbc:mysql://localhost:3306/employee";
	static String username = "root";
	static String password = "root";
	
	static Connection con = null;
	
	public static Connection requestConnector() throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection(url,username,password);
		return con;
		
	}
	
}
