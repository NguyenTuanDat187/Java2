/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package unityy;

/**
 *
 * @author sn456
 */
public class Playlist {
    private String  tieuDe;
    private String  tacGia ;
    private int   soLuong ;
    private String  theLoai ;

    public Playlist() {
    }

    public Playlist(String tieuDe, String tacGia, int soLuong, String theLoai) {
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        this.soLuong = soLuong;
        this.theLoai = theLoai;
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public void setTieuDe(String tieuDe) {
        this.tieuDe = tieuDe;
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }
    
    
    
}
