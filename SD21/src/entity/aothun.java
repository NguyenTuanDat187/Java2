/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;


/**
 *
 * @author sn456
 */
public class aothun {
    private int maaothun;
    private String ten ;
    private boolean  loai;
private String diachi;

    public int getMaaothun() {
        return maaothun;
    }

    public void setMaaothun(int maaothun) {
        this.maaothun = maaothun;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public boolean isLoai() {
        return loai;
    }

    public void setLoai(boolean loai) {
        this.loai = loai;
    }

    public String getDiachi() {
        return diachi;
    }

    public void setDiachi(String diachi) {
        this.diachi = diachi;
    }

    public aothun(int maaothun, String ten, boolean loai, String diachi) {
        this.maaothun = maaothun;
        this.ten = ten;
        this.loai = loai;
        this.diachi = diachi;
    }

}
