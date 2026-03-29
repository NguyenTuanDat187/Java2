/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import db.Dbconnext;
import java.util.ArrayList;
import java.util.List;
import unityy.Playlist;
import java.sql.*;

/**
 *
 * @author sn456
 */
public class Playlisstreponse {
   public  List<Playlist>getAll (){
       List<Playlist> lt = new ArrayList<>();
       String sql = "SELECT * FROM [Playlist]";
       try (Connection con = Dbconnext.getConnection();
               PreparedStatement ps = con.prepareStatement(sql);
               ResultSet rs = ps.executeQuery()
              ){
           while (rs.next()) {
               Playlist playlist = new Playlist(
               rs.getString("TieuDe"),
                       rs.getString("TenTacGia"),
                       rs.getInt("SoLuong"),
                       rs.getString("TheLoai")
                       
               );
               lt.add(playlist);
               
           }
       } catch (Exception e) {
       }
       return lt;
   }
    
}
