/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import entity.aothun;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author sn456
 */
public class aothunService {

    List<aothun> listAOthun = new ArrayList<>();

    public aothunService() {
        listAOthun.add(new aothun(1, "ao do ", true, "jahsdajsd"));
        listAOthun.add(new aothun(1, "ao do ", true, "jahsdajsd"));

        listAOthun.add(new aothun(1, "ao do ", true, "jahsdajsd"));

        listAOthun.add(new aothun(1, "ao do ", true, "jahsdajsd"));

    }
    public  List<aothun> ListaoThun (){
        return ListaoThun();
    }
    
    public  void AddaoThun (aothun addaothun){
        
        listAOthun.add(addaothun);
    }
    private void updateAothun (int index ,aothun upaothun){
        
        listAOthun.set(index, upaothun);
    }
    private void DeleteAothun (int xoaindex){
        listAOthun.remove(xoaindex);
        
        
    }
}

       

    
