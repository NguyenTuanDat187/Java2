/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication4;

import java.sql.Connection; // Cần cho đối tượng kết nối
import java.sql.SQLException; // Cần cho xử lý lỗi (Exception)
import com.microsoft.sqlserver.jdbc.SQLServerDataSource; // Cần cho DataSource
/**
 *
 * @author sn456
 */
public class JavaApplication4 {

 public static void main(String[] args) {

        SQLServerDataSource ds = new SQLServerDataSource();
        ds.setServerName("NguyenTuanDat");      // Hoặc dùng "NguyenTuanDat"
        ds.setInstanceName("SQLEXPRESS");   // Instance của bạn
        ds.setPortNumber(1433);             // Cổng SQL Server
        ds.setDatabaseName("master");
        ds.setUser("sa");
        ds.setPassword("Dat1872004");
        ds.setTrustServerCertificate(true);

        try (Connection conn = ds.getConnection()) {
            System.out.println("✅ Kết nối SQL Server thành công!");
        } catch (SQLException e) {
            System.out.println("❌ Lỗi kết nối: ");
            e.printStackTrace();
        }
    }
    
}
