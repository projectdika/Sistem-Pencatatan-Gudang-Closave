/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package service;
import java.util.List;
import model.modelSupplier;
/**
 *
 * @author dika mahendra
 */
public interface serviceSupplier {
    void tambahData(modelSupplier mod_sup);
    void perbaruiData(modelSupplier mod_sup);
    void hapusData(modelSupplier mod_sup);
    
    modelSupplier getByid (String id);
    
    List<modelSupplier> ambilData();
    List<modelSupplier> pencarian(String id);
    
    String nomer();
}
