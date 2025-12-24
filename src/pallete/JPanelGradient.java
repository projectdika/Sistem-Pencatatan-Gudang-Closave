/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pallete;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

/**
 *
 * @author dika mahendra
 */
public class JPanelGradient extends JPanel{
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        // Membuat gambar lebih halus (Antialiasing)
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int w = getWidth();
        int h = getHeight();
        
        // Warna awal (atas) dan warna akhir (bawah)
        Color color1 = new Color(128, 218, 245); // Biru muda (seperti tombol Anda)
        Color color2 = Color.WHITE;               // Putih
        
        // GradientPaint(x1, y1, warna1, x2, y2, warna2)
        // Untuk vertikal: x sama, y berbeda (0 ke h)
        // Untuk horizontal: y sama, x berbeda (0 ke w)
        GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
        
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, w, h);
    }
}
