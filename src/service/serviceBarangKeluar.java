/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package service;
import java.util.List;
import model.modelBarangKeluar;
/**
 *
 * @author dika mahendra
 */
public interface serviceBarangKeluar {
    void tambahData(modelBarangKeluar modkeluar);
   
    modelBarangKeluar getByid(String id);
    List<modelBarangKeluar>ambilData();
    List<modelBarangKeluar>pencarian();
    String nomer();

}
