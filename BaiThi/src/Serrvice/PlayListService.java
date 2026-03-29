/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Serrvice;

import java.util.ArrayList;
import java.util.List;
import repository.Playlisstreponse;
import unityy.Playlist;

/**
 *
 * @author sn456
 */
public class PlayListService {
    List<Playlist> pllt = new ArrayList<>();
    Playlisstreponse playlisstreponse = new Playlisstreponse();

    public PlayListService() {
        this.playlisstreponse = new Playlisstreponse();
               
    }
    
    
    public List<Playlist> getList (){
        return playlisstreponse.getAll();
    }
    
}
