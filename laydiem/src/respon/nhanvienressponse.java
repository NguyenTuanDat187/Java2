/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package respon;

import entity.SinhVien;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import util.DbConnect;

/**
 *
 * @author sn456
 */
public class nhanvienressponse {
   
        public  List<SinhVien>getAll (){
            List<SinhVien>ltsv = new ArrayList<>();
            String sql = "SELECT * FROM [SinhVien]";
            try (Connection con = DbConnect.getConnection();
                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();){
                while (rs.next()) {
                  SinhVien  sinhVien = new SinhVien(
                  rs.getString("Ma"),
                          rs.getString("Ten"),
                          rs.getInt("NamSinh"),
                          rs.getBoolean("GioiTinh")
                  );
                  ltsv.add(sinhVien);
                  
                    
                }
            } catch (Exception e) {
            }
            return ltsv;
        }

    

}
 
   
  
 


