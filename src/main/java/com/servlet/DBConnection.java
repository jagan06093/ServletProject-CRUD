package com.servlet;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection getConnection(){
		try{
			Class.forName("org.postgresql.Driver");
		return DriverManager.getConnection("jdbc:postgresql://localhost:5432/project_db","postgres","CJlemon609@@");
		}catch (Exception e) {
			System.out.println("Connection error "+ e.getMessage());
			return null;
		}
		
	}
	


}
