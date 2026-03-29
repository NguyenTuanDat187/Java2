/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import entity.KhachHang;
import java.util.ArrayList;
import java.util.List;
import responstory.KhachHangResponstory;

/**
 *
 * @author sn456
 */     
public class KhachHangService {
  private List<KhachHang>ListKH = new ArrayList<>();
  private KhachHangResponstory khachHangResponstory = new KhachHangResponstory();

    public KhachHangService() {
      this.khachHangResponstory = new KhachHangResponstory();
      
        
    
    }
  
  
  
  
  public List<KhachHang> getListKH(){
      return khachHangResponstory.getAllKH();
  }
  
 }
         


