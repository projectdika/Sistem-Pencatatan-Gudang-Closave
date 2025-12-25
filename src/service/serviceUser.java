/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package service;
import java.util.List;
import model.modelUser;
/**
 *
 * @author dika mahendra
 */
public interface serviceUser {
    void tambahData(modelUser moduser);
    void perbaruiData(modelUser moduser);
    void hapusData(modelUser moduser);

    modelUser getByid (String id);
    
    List<modelUser> ambilData();
    List<modelUser>pencarian();
    
    
    String nomer();
    
}
