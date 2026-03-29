/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Entity.ThucVat;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author sn456
 */
public class ThucVatService {

    List<ThucVat> ListThucVat = new ArrayList<>();

    public ThucVatService() {
        ListThucVat.add(new ThucVat("m1", "hoa sen", "loại 1 ", "ao ho ", 3));
        ListThucVat.add(new ThucVat("m2", "hoa súng", "loại 1 ", "ao  ", 2));
        ListThucVat.add(new ThucVat("m3", "cay da ", "loại 3 ", "tren can  ", 4));
        ListThucVat.add(new ThucVat("m5", "hoa cococ", "loại 6 ", "can  ", 3));
        ListThucVat.add(new ThucVat("m9", "cay co ", "loại 1 ", "tren k  ", 7));

    }


    public List<ThucVat>getListThucVat (){
        return ListThucVat;
    }
    
    public void AddThucVat(ThucVat addthucVat){
        ListThucVat.add(addthucVat);
    }
    public void XoaThucVat(int i){
        ListThucVat.remove(i);
    }
    
       

}
