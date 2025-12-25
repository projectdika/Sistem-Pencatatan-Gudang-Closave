/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author dika mahendra
 */
public class modelBarangKeluar {

    private String keluar_id;
    private String tanggal_keluar;
    private modelUser user_id;
    private String catatan;
    
    public String getKeluar_id() {
        return keluar_id;
    }

    public void setKeluar_id(String keluar_id) {
        this.keluar_id = keluar_id;
    }

    public String getTanggal_keluar() {
        return tanggal_keluar;
    }

    public void setTanggal_keluar(String tanggal_keluar) {
        this.tanggal_keluar = tanggal_keluar;
    }

    public modelUser getUser_id() {
        return user_id;
    }

    public void setUser_id(modelUser user_id) {
        this.user_id = user_id;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }
}
