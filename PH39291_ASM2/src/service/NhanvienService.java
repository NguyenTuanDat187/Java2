/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import entity.NhanVien;
import java.util.ArrayList;
import java.util.List;
import reponstory.NhanvienReponstory;



/**
 *
 * @author sn456
 */
public class NhanvienService {
    List<NhanVien> ltnv = new ArrayList<>();
    NhanvienReponstory nhanvienReponstory =new NhanvienReponstory();

    public NhanvienService() {
        this.nhanvienReponstory = new NhanvienReponstory();
        
    }
    
    public  List<NhanVien> getList(){
     return nhanvienReponstory.getAll();
}
    
    public int delete (String i ){
        return nhanvienReponstory.Delete(i);
        
    }
    

}
    

