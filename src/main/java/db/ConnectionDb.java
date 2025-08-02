package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConnectionDb {
	
	private static Connection connection = null;
	
	public static Connection getConnection() {
		if(connection == null) {
			try {
				String dbUrl = "jdbc:mysql://localhost:3306/test_http";
				String dbUser = "root";
				String dbPassword = "aluno";
				connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
			} catch (Exception e) {
				System.out.println("Erro de conexão.");
			}
		}
		return connection;
	}
	
    public static void closeConnection() {
        if(connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
            	System.out.println("Erro ao fechar conexão. Caused by: " + e.getMessage());
            }
        }
    }
    
    public static void closeResultSet(ResultSet rs) {
        if(rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
            	System.out.println("Erro ao fechar ResultSet. Caused by: " + e.getMessage());
            }
        }
    }

}
