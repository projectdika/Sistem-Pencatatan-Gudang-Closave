/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tabelmodel;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.AbstractTableModel;
import model.modelBarang;

/**
 *
 * @author dika mahendra
 */
public class tabelmodBarang extends AbstractTableModel{
    
    private List<modelBarang> list = new ArrayList<>();
    
    public void tambahData(modelBarang modbar){
        list.add(modbar);
        fireTableRowsInserted(list.size() - 1, list.size() -1);
        JOptionPane.showMessageDialog(null, "Data Berhasil di Tambah");
    }
    
    public void perbaruiData(int row, modelBarang modbar){
        list.add(row,modbar);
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
    
    public void setData(List<modelBarang>list){
        clear();
        this.list.addAll(list);
        fireTableDataChanged();
    }
    
    public void setData(int index, modelBarang modbar){
        list.set(index,modbar);
        fireTableRowsUpdated(index,index);
    }
    
    public modelBarang getData(int index){
        return list.get(index);
    }
    
    @Override
    public int getRowCount() {
        return list.size();
    }
    
    private final String[] columnNames = {"No", "Id Barang","Id Kategori", "Nama Kategori", "Nama Barang", "Satuan", "Harga", "Stok"};

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        if (columnIndex==0){
            return "  " + (rowIndex + 1);
        } else {
            switch (columnIndex - 1){
                case 0: return list.get(rowIndex).getBarang_id();
                case 1: return list.get(rowIndex).getKategori_barang().getKategori_id();
                case 2: return list.get(rowIndex).getKategori_barang().getNama_kategori();
                case 3: return list.get(rowIndex).getNama_barang();
                case 4: return list.get(rowIndex).getSatuan();
                case 5: return list.get(rowIndex).getHarga();
                case 6: return list.get(rowIndex).getStok();
                default: return null;
            }
        }
    }
    
    public String getColumnName(int column){
        if (column == 0){
            return "   " + columnNames[column];
        } else{
            return columnNames[column];
        }
        
    }
    
}
