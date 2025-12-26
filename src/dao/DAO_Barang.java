package dao;

import java.sql.Connection;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import model.modelBarang;
import model.modelKategori;
import service.serviceBarang;
import java.util.Date;

public class DAO_Barang implements serviceBarang {

    private Connection conn;
    
    public DAO_Barang(){
        conn = new database.db_connection().getConnection();
    }
    
    
    @Override
    public void tambahData(modelBarang modbar) {
        PreparedStatement st = null;
        String sql = "INSERT INTO barang (barang_id, kategori_id, nama_barang, satuan, harga, stok) VALUES (?, ?, ?, ?, ?, ?)";
        
        try{
            st = conn.prepareStatement(sql);
            
            st.setString(1, modbar.getBarang_id());
            st.setString(2, modbar.getKategori_barang().getKategori_id());
            st.setString(3, modbar.getNama_barang());
            st.setString(4, modbar.getSatuan());
            st.setLong(5, modbar.getHarga());
            st.setInt(6, modbar.getStok());
            
            st.executeUpdate();
        }catch (SQLException ex){
             Logger.getLogger(DAO_Barang.class.getName()). log(Level.SEVERE, null, ex);
        }finally{
            if (st!=null){
                try{
                    st.close();
                }catch (SQLException ex){
                    Logger.getLogger(DAO_Barang.class.getName()). log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public void perbaruiData(modelBarang modbar) {
        PreparedStatement st = null;
        String sql = "UPDATE barang SET kategori_id=?, nama_barang=?, satuan=?, harga=?, stok=? WHERE barang_id='"+modbar.getBarang_id()+"'";
        
        try{
            st = conn.prepareStatement(sql);
           
            st.setString(1, modbar.getKategori_barang().getKategori_id());
            st.setString(2, modbar.getNama_barang());
            st.setString(3, modbar.getSatuan());
            st.setLong(4, modbar.getHarga());
            st.setInt(5, modbar.getStok());
            
            st.executeUpdate();
        }catch (SQLException ex){
            JOptionPane.showMessageDialog(null, "Perbarui Data Gagal");
            Logger.getLogger(DAO_Barang.class.getName()). log(Level.SEVERE, null, ex);
        }finally{
            if (st!=null){
                try{
                    st.close();
                }catch (SQLException ex){
                    Logger.getLogger(DAO_Barang.class.getName()). log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public void hapusData(modelBarang modbar) {
        PreparedStatement st = null;
        String sql = "DELETE FROM barang WHERE barang_id=?";
        try{
            st = conn.prepareStatement(sql);
            
            st.setString(1, modbar.getBarang_id());
            
            st.executeUpdate();
        }catch (SQLException ex){ 
            java.util.logging.Logger.getLogger(DAO_Barang.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public modelBarang getByid(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<modelBarang> GetDataByID() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<modelBarang> GetData() {
        PreparedStatement st = null;
        List<modelBarang> list = new ArrayList<>(); // Inisialisasi list di awal
        ResultSet rs = null;
        String sql = "SELECT bg.barang_id, bg.kategori_id, jb.nama_kategori, bg.nama_barang, bg.satuan, bg.harga, bg.stok " +
                     "FROM barang bg " + "INNER JOIN kategori jb ON jb.kategori_id = bg.kategori_id";

        try {
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                modelBarang mobar = new modelBarang();
                modelKategori jbar = new modelKategori();

                // Pastikan string di dalam get...("") sesuai dengan nama kolom di query SELECT di atas
                mobar.setBarang_id(rs.getString("barang_id")); 
                jbar.setKategori_id(rs.getString("kategori_id"));
                jbar.setNama_kategori(rs.getString("nama_kategori"));
                mobar.setNama_barang(rs.getString("nama_barang"));
                mobar.setSatuan(rs.getString("satuan"));
                mobar.setHarga(rs.getLong("harga"));
                mobar.setStok(rs.getInt("stok"));

                mobar.setKategori_barang(jbar);
                list.add(mobar);
            }
            return list;
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(DAO_Barang.class.getName()).log(Level.SEVERE, null, ex);
            return new ArrayList<>(); // PERBAIKAN 3: Jangan return null! Return list kosong.
        } finally {
            // ... (blok finally tetap sama)
            if (st != null) { try { st.close(); } catch (SQLException ex) {Logger.getLogger(DAO_Barang.class.getName()).log(Level.SEVERE, null, ex);} }
            if (rs != null) { try { rs.close(); } catch (SQLException ex) {Logger.getLogger(DAO_Barang.class.getName()).log(Level.SEVERE, null, ex);} }
        }
    }

    @Override
    public List<modelBarang> pencarian(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<modelBarang> pencarian2(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String nomer() {
        PreparedStatement st = null;
        ResultSet rs  = null;
        String urutan = null;
        
        Date now = new Date();
        SimpleDateFormat tanggal = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat noformat = new SimpleDateFormat("yyMM");
        String tgl = tanggal.format(now);
        String no = noformat.format(now);
        
        String sql = "SELECT RIGHT(barang_id, 3) AS Nomor " + 
             "FROM barang " + 
             "WHERE barang_id LIKE 'B" + no + "%' " + 
             "ORDER BY barang_id DESC " +  
             "LIMIT 1";
        
        try{
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();
            
            if(rs.next()){
                int nomor = Integer.parseInt(rs.getString("Nomor"));
                nomor++;
                urutan = "B" + no + String.format("%03d", nomor);
            }else{
                urutan = "B" + no + "001";
            }
        }catch (SQLException ex){
            java.util.logging.Logger.getLogger(DAO_Barang.class.getName()).log(Level.SEVERE,null, ex);
        }finally {
            if (st !=null){
                try{
                    st.close();
                } catch(SQLException ex){
                    java.util.logging.Logger.getLogger(DAO_Barang.class.getName()).log(Level.SEVERE,null, ex);
                }
            }
        }
        
        return urutan;
    }

    @Override
    public String nomer2() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
  
}