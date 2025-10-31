package com.nextstep.DbConn;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conn {

	public static Connection getConnection() throws Exception{
		Class.forName("com.mysql.cj.jdbc.Driver");
    	Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/employees", "root", "");
		return conn;
	}
}
