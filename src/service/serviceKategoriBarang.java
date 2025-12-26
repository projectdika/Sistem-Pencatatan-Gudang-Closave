package service;

import java.util.List;
import model.modelKategori;

public interface serviceKategoriBarang {
    void tambahData(modelKategori modkat);
    void perbaruiData(modelKategori modkat);
    void hapusData(modelKategori modkat);
    
    modelKategori getByid(String id);
    List<modelKategori> GetData();
    List<modelKategori> pencarian(String id);
    
    String nomer();
    
    // WAJIB ADA BARIS INI JIKA DI DAO ADA @OVERRIDE
    boolean validasiNamaKategoriBarang(modelKategori modkat);
}