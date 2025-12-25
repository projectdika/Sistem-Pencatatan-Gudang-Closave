/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author dika mahendra
 */
public class modelBarang {

    
    private String barang_id;
    private modelKategori kategori_barang;
    private String nama_barang;
    private Integer satuan;
    private Long harga;
    private Integer stok;
    
    public String getBarang_id() {
        return barang_id;
    }

    public void setBarang_id(String barang_id) {
        this.barang_id = barang_id;
    }

    public modelKategori getKategori_barang() {
        return kategori_barang;
    }

    public void setKategori_barang(modelKategori kategori_barang) {
        this.kategori_barang = kategori_barang;
    }

    public String getNama_barang() {
        return nama_barang;
    }

    public void setNama_barang(String nama_barang) {
        this.nama_barang = nama_barang;
    }

    public Integer getSatuan() {
        return satuan;
    }

    public void setSatuan(Integer satuan) {
        this.satuan = satuan;
    }

    public Long getHarga() {
        return harga;
    }

    public void setHarga(Long harga) {
        this.harga = harga;
    }

    public Integer getStok() {
        return stok;
    }

    public void setStok(Integer stok) {
        this.stok = stok;
    }
}
