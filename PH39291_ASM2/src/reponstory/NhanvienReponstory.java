/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reponstory;

import entity.NhanVien;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import util.DBconect;



/**
 *
 * @author sn456
 */
public class NhanvienReponstory {

   public List <NhanVien> getAll (){
       List<NhanVien>lt = new ArrayList<>();
       String sql = "SELECT * FROM [NhanVien]";
       try (Connection con = DBconect.getConnection();
               PreparedStatement ps = con.prepareStatement(sql);
               ResultSet rs = ps.executeQuery()){
           while (rs.next()) {
                NhanVien nhanVien;
               nhanVien = new NhanVien(
                       rs.getString("Ma"),
                       rs.getString("Ten"),
                       rs.getBoolean("GioiTinh"), 
                       rs.getString("DiaChi") 

                );
                lt.add(nhanVien);
           }
          
       } catch (Exception e) {
       }
               return lt;
   }

   public int Delete (String ma ){
       int i =0 ;
       String sql = "DELETE *FROM [NhanVien]WHERE Ma = ?";
       try (Connection con = DBconect.getConnection();
               PreparedStatement ps = con.prepareStatement(sql);
               ){
           ps.setString(1, ma);
           i = ps.executeUpdate();
           
                
           
       } catch (Exception e) {
       }
       return i;
       
   }
    
    
   

    

}
