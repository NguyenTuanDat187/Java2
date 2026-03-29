/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author sn456
 */
public class SinhVien {

    private String name;
    private int age;
    private String masv;
    private String address;
    private boolean sex;

    public SinhVien(String name, int age, String masv, String address, boolean sex) {
        this.name = name;
        this.age = age;
        this.masv = masv;
        this.address = address;
        this.sex = sex;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getMasv() { return masv; }
    public void setMasv(String masv) { this.masv = masv; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public boolean isSex() { return sex; }
    public void setSex(boolean sex) { this.sex = sex; }
}


