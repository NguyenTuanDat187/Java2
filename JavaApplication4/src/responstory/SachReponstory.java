/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package responstory;

import entity.Sach;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import util.Dbconnect;

/**
 *
 * @author sn456
 */
public class SachReponstory {

   
    
     public List<Sach> getAll() {
        List<Sach> LtSACH = new ArrayList<>();
        String sql = "SELECT * FROM [QuanLySach]";
        try (Connection con = Dbconnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
                Sach sach = new Sach(
                        rs.getString("maSach"),
                        rs.getString("tenSach"),
                        rs.getInt("giaSach"),
                        rs.getBoolean("trangThai")
                );
                    LtSACH.add(sach);

            }
        } catch (Exception e) {
// Thêm lệnh in lỗi để biết nguyên nhân thất bại
        System.err.println("Lỗi truy vấn SQL trong SachReponstory.getAll():");
        e.printStackTrace();
        }
        return LtSACH;
    }
    
    public  int Delete (String  sach){
        String sql = "DELETE FROM [QuanLySach]  WHERE maSach = ?";
        int index = 0 ;
        try (Connection con = Dbconnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql);){
            ps.setString(1, sach);
            index = ps.executeUpdate();
            
            
        } catch (Exception e) {
            System.err.println("Lỗi xóa ");
            e.printStackTrace();
        }
        return index;
    }
   
}

