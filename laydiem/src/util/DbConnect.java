/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
import java.sql.Connection;    
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author sn456
 */
public class DbConnect {
     public static final String HOST_NAME = "localhost";
    public static final String PORT = "1433";
    public static final String DBNAME = "PTPM_FINALLY_JAVA_MOB1024";
    public static final String USERNAME = "sa";
    public static final String PASSWORD = "Dat1872004";

    /**
     * Kết nối SQL Server
     * @throws java.sql.SQLException
     */
    public static Connection getConnection() throws SQLException {
        String connectionUrl =
                "jdbc:sqlserver://" + HOST_NAME + ":" + PORT + ";" +
                "databaseName=" + DBNAME + ";" +
                "encrypt=true;trustServerCertificate=true;";

        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            return DriverManager.getConnection(connectionUrl, USERNAME, PASSWORD);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void main(String[] args) throws SQLException {
        System.out.println("Kết nối: " + getConnection());
    }
}
