/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author dika mahendra
 */
public class modelBarangMasuk {

    private String masuk_id;
    private String tanggal_masuk;
    private Long total_barang_masuk;
    private modelSupplier id_supplier;
    private modelUser user_id;
    
    public String getMasuk_id() {
        return masuk_id;
    }

    public void setMasuk_id(String masuk_id) {
        this.masuk_id = masuk_id;
    }

    public String getTanggal_masuk() {
        return tanggal_masuk;
    }

    public void setTanggal_masuk(String tanggal_masuk) {
        this.tanggal_masuk = tanggal_masuk;
    }

    public Long getTotal_barang_masuk() {
        return total_barang_masuk;
    }

    public void setTotal_barang_masuk(Long total_barang_masuk) {
        this.total_barang_masuk = total_barang_masuk;
    }

    public modelSupplier getId_supplier() {
        return id_supplier;
    }

    public void setId_supplier(modelSupplier id_supplier) {
        this.id_supplier = id_supplier;
    }

    public modelUser getUser_id() {
        return user_id;
    }

    public void setUser_id(modelUser user_id) {
        this.user_id = user_id;
    }
}
