/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tabelmodel;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.AbstractTableModel;
import model.modelKategori;

/**
 *
 * @author dika mahendra
 */
public class tabelmodKategoriBarang extends AbstractTableModel{
    
    private List<modelKategori> list = new ArrayList<>();
    
    public void tambahData(modelKategori mod_jenbar){
        list.add(mod_jenbar);
        fireTableRowsInserted(list.size() - 1, list.size() -1);
        JOptionPane.showMessageDialog(null, "Data Berhasil di Tambah");
    }
    
    public void perbaruiData(int row, modelKategori mod_jenbar){
        list.add(row,mod_jenbar);
        fireTableDataChanged();
        JOptionPane.showMessageDialog(null, "Data Berhasil di Perbarui");
    }
    
    public void hapusData(int index){
        list.remove(index);
        fireTableRowsDeleted(index,index);
        JOptionPane.showMessageDialog(null, "Data Berhasil di ");
    }
    
    public void clear(){
        list.clear();
        fireTableDataChanged();
    }
    
    public void setData(List<modelKategori>list){
        clear();
        this.list.addAll(list);
        fireTableDataChanged();
    }
    
    public void setData(int index, modelKategori mod_jenbar){
        list.set(index,mod_jenbar);
        fireTableRowsUpdated(index,index);
    }
    
    public modelKategori getData(int index){
        return list.get(index);
    }
    
    @Override
    public int getRowCount() {
        return list.size();
    }
    

    @Override
    public int getColumnCount() {
        return 2;
    }

    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
            switch (columnIndex){
                case 0: return list.get(rowIndex).getKategori_id();
                case 1: return list.get(rowIndex).getNama_kategori();

                default: return null;
            }
    }
    
    public String getColumnName(int column){
        switch (column){
            case 0: return "Id Kategori";
            case 1: return "Nama Kategori";
            
            default: return null;
        }
        
    }
    
}
