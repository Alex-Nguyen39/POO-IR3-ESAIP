package appRencontre.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyConnection {
	static String jdbUrl = "jdbc:mysql://localhost:3306/apprencontre_bdd";
	static String user = "root";
	static String password = "root";
	static Connection conn = null;

	// 1. Get a connection to database
	public static Connection getConnection() throws SQLException {

		conn = DriverManager.getConnection(jdbUrl, user, password);

		return conn;
	}

}
