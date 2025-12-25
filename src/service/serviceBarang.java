/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package service;
import java.util.List;
import model.modelBarang;
/**
 *
 * @author dika mahendra
 */
public interface serviceBarang {
    void tambahData(modelBarang modbar);
    void perbaruiData(modelBarang modbar);
    void hapusData(modelBarang mobar);
    
    modelBarang getByid (String id); 
    
    List<modelBarang> ambilData();
    List<modelBarang> ambilData2();
    
    List<modelBarang> pencarian(String id);
    List<modelBarang> pencarian2(String id);

    String nomer();
    String nomer2();
}
