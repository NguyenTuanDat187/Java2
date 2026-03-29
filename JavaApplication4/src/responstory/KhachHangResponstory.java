/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package responstory;

import entity.KhachHang;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import util.Dbconnect;

/**
 *
 * @author sn456
 */
public class KhachHangResponstory {

    public List<KhachHang> getAllKH() {

        List<KhachHang> listKH = new ArrayList<>();
        String sql = "SELECT * FROM [User]";

        try (Connection con = Dbconnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                KhachHang kh = new KhachHang(
                        rs.getString("maKh"),
                        rs.getString("tenKh"),
                        rs.getInt("tuoiKh"),
                        rs.getBoolean("gioiTinh"),
                        rs.getString("loaiKh")
                );

                listKH.add(kh);   
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return listKH;
    }
}

        

