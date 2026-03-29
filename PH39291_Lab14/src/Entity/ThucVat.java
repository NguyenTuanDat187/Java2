/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

/**
 *
 * @author sn456
 */
public class ThucVat {
 private String ma ;
 private String ten ;
  private String loai ;
   private String khuVucSong ;

    private int SoNamTuoi ;

    public ThucVat(String ma, String ten, String loai, String khuVucSong, int SoNamTuoi) {
        this.ma = ma;
        this.ten = ten;
        this.loai = loai;
        this.khuVucSong = khuVucSong;
        this.SoNamTuoi = SoNamTuoi;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getLoai() {
        return loai;
    }

    public void setLoai(String loai) {
        this.loai = loai;
    }

    public String getKhuVucSong() {
        return khuVucSong;
    }

    public void setKhuVucSong(String khuVucSong) {
        this.khuVucSong = khuVucSong;
    }

    public int getSoNamTuoi() {
        return SoNamTuoi;
    }

    public void setSoNamTuoi(int SoNamTuoi) {
        this.SoNamTuoi = SoNamTuoi;
    }

     
     


 
    
}
