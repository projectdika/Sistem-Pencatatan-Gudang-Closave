/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package service;

import java.util.List;
import model.modelBarangKeluar;
import model.modelBarangMasuk;

/**
 *
 * @author dika mahendra
 */
public interface serviceBarangMasuk {
    void tambahData(modelBarangMasuk modmasuk);
    void perbaruiData(String masuk_id);
   
    modelBarangMasuk getByid(String id);
    List<modelBarangMasuk>ambilData();
    List<modelBarangMasuk>pencarian();
    String nomer();
}
