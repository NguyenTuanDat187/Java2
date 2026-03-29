/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reponstory;

import entity.Sach;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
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

        }
        return LtSACH;
    }
}
