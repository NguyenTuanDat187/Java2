/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import entity.SinhVien;
import java.util.ArrayList;
import java.util.List;
import respon.nhanvienressponse;





/**
 *
 * @author sn456
 */
public class nhanvienService {
    List<SinhVien>lt = new ArrayList<>();
    nhanvienressponse service = new nhanvienressponse();

    public nhanvienService() {
        this.service = new nhanvienressponse();
        
        
    }
    public List<SinhVien> getLisst (){
        return service.getall();
    }
    
    public int delete (String ma )
    {
        return service.Delete(ma);
        
    }    
    
    
}
