package dao;

import java.sql.Connection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import model.modelKategori;
import service.serviceKategoriBarang;
import model.modelBarang; // Bisa dihapus jika tidak dipakai

public class DAO_KategoriBarang implements serviceKategoriBarang {

    private Connection conn;
    
    public DAO_KategoriBarang(){
        conn = new database.db_connection().getConnection();
    }
    
    @Override
    public void tambahData(modelKategori mod_jenbar) {
        PreparedStatement st = null;
        // PERBAIKAN 1: Hapus koma setelah nama_kategori
        String sql = "INSERT INTO kategori (kategori_id, nama_kategori) VALUES (?, ?)";
        
        try{
            st = conn.prepareStatement(sql);
            
            st.setString(1, mod_jenbar.getKategori_id());
            st.setString(2, mod_jenbar.getNama_kategori());
            
            st.executeUpdate();
            
        }catch (SQLException ex){
             Logger.getLogger(DAO_KategoriBarang.class.getName()). log(Level.SEVERE, null, ex);
        }finally{
            if (st!=null){
                try{
                    st.close();
                }catch (SQLException ex){
                    Logger.getLogger(DAO_KategoriBarang.class.getName()). log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public void perbaruiData(modelKategori mod_jenbar) {
        PreparedStatement st = null;
        // PERBAIKAN 2: Hapus koma sebelum WHERE.
        // Update Nama berdasarkan ID. Jangan update ID-nya.
        String sql = "UPDATE kategori SET nama_kategori=? WHERE kategori_id=?";
        
        try{
            st = conn.prepareStatement(sql);
            
            st.setString(1, mod_jenbar.getNama_kategori()); // Parameter 1: Nama Baru
            st.setString(2, mod_jenbar.getKategori_id());   // Parameter 2: ID Lama (Where)
            
            st.executeUpdate();
        }catch (SQLException ex){
            Logger.getLogger(DAO_KategoriBarang.class.getName()). log(Level.SEVERE, null, ex);
        }finally{
            if (st!=null){
                try{
                    st.close();
                }catch (SQLException ex){
                    Logger.getLogger(DAO_KategoriBarang.class.getName()). log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public void hapusData(modelKategori mod_jenbar) {
        PreparedStatement st = null;
        String sql = "DELETE FROM kategori WHERE kategori_id=?";
        try{
            st = conn.prepareStatement(sql);
            
            st.setString(1, mod_jenbar.getKategori_id());
            
            st.executeUpdate();
        }catch (SQLException ex){ 
            java.util.logging.Logger.getLogger(DAO_KategoriBarang.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            if (st!=null){
                try{
                    st.close();
                }catch (SQLException ex){
                    java.util.logging.Logger.getLogger(DAO_KategoriBarang.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public modelKategori getByid(String id) {
        PreparedStatement st = null;
        ResultSet rs = null;
        modelKategori mokat = null;
        String sql = "SELECT * FROM kategori WHERE kategori_id=?";
        try{
            st = conn.prepareStatement(sql);
            // PERBAIKAN 3: Gunakan parameter 'id' yang dikirim, bukan bikin object baru
            st.setString(1, id);
            
            rs = st.executeQuery();
            if (rs.next()){
                mokat = new modelKategori();
                mokat.setKategori_id(rs.getString("kategori_id"));
                mokat.setNama_kategori(rs.getString("nama_kategori"));
            }
            return mokat;
        }catch (SQLException ex){ 
            java.util.logging.Logger.getLogger(DAO_KategoriBarang.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }finally{
            if (st!=null){ try{ st.close(); }catch (SQLException ex){ java.util.logging.Logger.getLogger(DAO_KategoriBarang.class.getName()).log(Level.SEVERE, null, ex); } }
            if (rs!=null){ try{ rs.close(); }catch (SQLException ex) { java.util.logging.Logger.getLogger(DAO_KategoriBarang.class.getName()).log(Level.SEVERE, null, ex); } }
        }
    }

    @Override
    public List<modelKategori> GetData() { // Sesuaikan nama method dengan Interface (Huruf Besar/Kecil)
        PreparedStatement st = null;
        List<modelKategori> list = new ArrayList<>();
        ResultSet rs = null;
        String sql = "SELECT * FROM kategori";

        try {
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                modelKategori mokat = new modelKategori();
                mokat.setKategori_id(rs.getString("kategori_id"));
                mokat.setNama_kategori(rs.getString("nama_kategori"));
                
                list.add(mokat);
            }
            return list;
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(DAO_KategoriBarang.class.getName()).log(Level.SEVERE, null, ex);
            return new ArrayList<>();
        } finally {
            if (st!=null){ try{ st.close(); }catch (SQLException ex){ java.util.logging.Logger.getLogger(DAO_KategoriBarang.class.getName()).log(Level.SEVERE, null, ex); } }
            if (rs!=null){ try{ rs.close(); }catch (SQLException ex){ java.util.logging.Logger.getLogger(DAO_KategoriBarang.class.getName()).log(Level.SEVERE, null, ex); } }
        }
    }

    @Override
    public String nomer() {
        PreparedStatement st = null;
        ResultSet rs  = null;
        String urutan = null;
        String sql = "SELECT RIGHT(kategori_id,3) AS Nomor FROM kategori ORDER BY Nomor DESC LIMIT 1";
        try{
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();
            if(rs.next()){
                int nomor = Integer.parseInt(rs.getString("Nomor"));
                nomor++;
                urutan = String.format("KB%03d", nomor);
            }else{
                urutan = "KB001";
            }
        }catch (SQLException ex){
            java.util.logging.Logger.getLogger(DAO_KategoriBarang.class.getName()).log(Level.SEVERE,null, ex);
        }finally {
            if (st !=null){ try{ st.close(); } catch(SQLException ex){ java.util.logging.Logger.getLogger(DAO_KategoriBarang.class.getName()).log(Level.SEVERE,null, ex); } }
        }
        return urutan;
    }

    // Method Validasi (PENTING: Gunakan ? agar aman dari error sintaks)
    @Override
    public boolean validasiNamaKategoriBarang(modelKategori mod_jenbar) {
        PreparedStatement st = null;
        ResultSet rs = null;
        boolean valid = false;
        
        // Cek apakah ada nama kategori yang sama, TAPI bukan punya ID ini (untuk edit)
        // Jika ID baru, pastikan ID di model kosong/sesuai
        String sql = "SELECT nama_kategori FROM kategori WHERE nama_kategori = ? AND kategori_id != ?";
        
        try{
            st = conn.prepareStatement(sql);
            st.setString(1, mod_jenbar.getNama_kategori());
            st.setString(2, mod_jenbar.getKategori_id());
            
            rs = st.executeQuery();
            if(rs.next()){
                // Kalau ketemu, berarti nama sudah dipakai orang lain
                JOptionPane.showMessageDialog(null, "Nama Kategori Telah Ada \nSilahkan Ganti Nama Kategori Lain", "Peringatan", JOptionPane.WARNING_MESSAGE);
                valid = false;
            }else { 
                valid = true;
            }
        } catch (SQLException ex){
            java.util.logging.Logger.getLogger(DAO_KategoriBarang.class.getName()).log(Level.SEVERE,null, ex);
        }finally {
             if (st !=null){ try{ st.close(); } catch(SQLException ex){ java.util.logging.Logger.getLogger(DAO_KategoriBarang.class.getName()).log(Level.SEVERE,null, ex); } }
        }
        return valid;
    }

    // Method yang tidak terpakai (biarkan throw exception atau return null)
    @Override
    public List<modelKategori> pencarian(String id) { throw new UnsupportedOperationException("Not supported yet."); }
    
    // Pastikan method ini ada di Interface kalau mau di Override, kalau tidak hapus @Override
    public List<modelBarang> pencarian2(String id) { throw new UnsupportedOperationException("Not supported yet."); }
    public String nomer2() { throw new UnsupportedOperationException("Not supported yet."); }
    public List<modelKategori> GetDataByID() { throw new UnsupportedOperationException("Not supported yet."); }
    public List<modelKategori> ambilData() { throw new UnsupportedOperationException("Not supported yet."); }
}