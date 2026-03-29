/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author sn456
 */
public class KhachHang {
     private String maKh ;
    private String tenKh ;
    private int tuoiKh;
    private boolean gioiTinh;
    private String loaiKh ;

    
    public KhachHang(String maKh, String tenKh, int tuoiKh, boolean gioiTinh, String loaiKh) {
        this.maKh = maKh;
        this.tenKh = tenKh;
        this.tuoiKh = tuoiKh;
        this.gioiTinh = gioiTinh;
        this.loaiKh = loaiKh;
    }

    public String getMaKh() {
        return maKh;
    }

    public void setMaKh(String maKh) {
        this.maKh = maKh;
    }

    public String getTenKh() {
        return tenKh;
    }

    public void setTenKh(String tenKh) {
        this.tenKh = tenKh;
    }

    public int getTuoiKh() {
        return tuoiKh;
    }

    public void setTuoiKh(int tuoiKh) {
        this.tuoiKh = tuoiKh;
    }

    public boolean isGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(boolean gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getLoaiKh() {
        return loaiKh;
    }

    public void setLoaiKh(String loaiKh) {
        this.loaiKh = loaiKh;
    }

   
}
