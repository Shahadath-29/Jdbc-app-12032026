package com.codegnan.javaapp12032026.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Dao {

		public static void loadDriverClass() {
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			} catch(ClassNotFoundException cnfEx) {
				cnfEx.printStackTrace();
			}
		}
		
		public static Connection createConnection() {
			Connection connection = null;
			
			try {
				connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050", "root" ,"Dad143@sis");
			} catch(SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
			
			return connection;
		}
		
		public static Statement createStatement(Connection connection) {
			Statement statement = null;
			
			try {
				statement = connection.createStatement();
			} catch(SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
			
			return statement;
		}
		
		public static ResultSet createResultSet(Statement statement, String sql) {
			ResultSet resultSet = null;
			
			try {
				resultSet = statement.executeQuery(sql);
			} catch(SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
			
			return resultSet;
		}
		
		public static int executeDml(Statement statement, String sql) {
			int noOfRowsAffected = 0;
			
			try {
				noOfRowsAffected = statement.executeUpdate(sql);
			} catch(SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
			
			return noOfRowsAffected;
		}
		
		public static void closeConnection(Connection connection) {
			try {
				if (connection != null) {
					connection.close();
				}
			} catch(SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
		
		public static void closeStatement(Statement statement) {
			try {
				if (statement != null) {
					statement.close();
				}
			} catch(SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
		
		public static void closeResultSet(ResultSet resultSet) {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch(SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
	}



