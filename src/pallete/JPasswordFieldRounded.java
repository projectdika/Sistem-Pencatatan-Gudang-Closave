/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pallete;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JPasswordField;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicPasswordFieldUI;
import java.awt.Font;

/**
 *
 * @author dika mahendra
 */
public class JPasswordFieldRounded extends JPasswordField {

    private RoundPasswordFieldUI textUI;

    public JPasswordFieldRounded() {
        textUI = new RoundPasswordFieldUI(this);
        setUI(textUI);
        setOpaque(false); // Penting agar background rounded terlihat transparan di sudut luar
        setFont(new Font("sansserif", Font.PLAIN, 16));
    }

    private class RoundPasswordFieldUI extends BasicPasswordFieldUI {

        private JPasswordField passwordField;
        private Border border;
        private int round = 15;

        public RoundPasswordFieldUI(JPasswordField passwordField) {
            this.passwordField = passwordField;
            border = new Border(10);
            border.setRound(round);
            passwordField.setBorder(border);
            passwordField.setOpaque(false);
            passwordField.setSelectionColor(Color.BLUE);
            passwordField.setSelectedTextColor(Color.WHITE);
            
            passwordField.addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    border.setColor(Color.CYAN); // Warna border saat diklik
                    passwordField.repaint();
                }

                @Override
                public void focusLost(FocusEvent e) {
                    border.setColor(Color.BLACK); // Warna border saat tidak aktif
                    passwordField.repaint();
                }
            });
        }

        @Override
        protected void paintBackground(Graphics g) {
            if (passwordField.isOpaque()) {
                // Jika opaque true, gambar kotak biasa
                super.paintBackground(g);
            } else {
                // Jika opaque false (default kita), gambar rounded background
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(passwordField.getBackground());
                // Gunakan fillRoundRect untuk mewarnai background, bukan drawRoundRect
                g2.fillRoundRect(0, 0, passwordField.getWidth(), passwordField.getHeight(), round, round);
                g2.dispose();
            }
        }
        
        // Inner class untuk Border Custom
        private class Border extends EmptyBorder {

            private Color focusColor = Color.CYAN;
            private Color color = Color.BLACK;
            private int round;

            public Border(int border) {
                super(border, border, border, border);
            }

            public Border() {
                this(5);
            }
            
            public void setRound(int round) {
                this.round = round;
            }

            public void setColor(Color color) {
                this.color = color;
            }

            @Override
            public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (c.isFocusOwner()) {
                    g2.setColor(focusColor);
                } else {
                    g2.setColor(color);
                }
                
                // Menggambar garis tepi (outline)
                g2.drawRoundRect(x, y, width - 1, height - 1, round, round);
                g2.dispose();
            }
        }
    }
}