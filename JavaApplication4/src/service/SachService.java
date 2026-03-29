/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import entity.Sach;
import java.util.ArrayList;
import java.util.List;
import responstory.SachReponstory;

/**
 *
 * @author sn456
 */
public class SachService {
    List<Sach> ListSach = new ArrayList<>();
   private SachReponstory sachReponstory = new SachReponstory();
    

    public SachService() {
        ListSach.add(new Sach("001", "tâttata", 9, true));
        this.sachReponstory = new SachReponstory();
    }
    public List<Sach> getList(){
        
        
        return sachReponstory.getAll();
            
    }
    
    
     public List<Sach> getListfixcung(){
        
        
        return ListSach;
            
    }
    
     public int  Delete (String maSach){
        return  sachReponstory.Delete(maSach);
       
         
     }
    
    
}
