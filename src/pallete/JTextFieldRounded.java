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
import java.util.ArrayList;
import java.util.List;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.metal.MetalTextFieldUI;
import java.awt.Font;

/**
 *
 * @author dika mahendra
 */
public class JTextFieldRounded extends JTextField {

    private TextFieldUI textUI;

    public JTextFieldRounded() {
        textUI = new TextFieldUI(this);
        setUI(textUI);
        setFont(new Font("sansserif", Font.PLAIN, 16));
    }

    private class TextFieldUI extends MetalTextFieldUI {

        private JTextField textfield;
        private Border border;
        private int round = 15;
        private List<String> items = new ArrayList<>();

        public void setRound(int round) {
            this.round = round;
            border.setRound(round);
            textfield.repaint();
        }

        public void setItems(List<String> items) {
            this.items = items;
        }

        public TextFieldUI(JTextField textfield) {
            this.textfield = textfield;
            border = new Border(10);
            border.setRound(round);
            textfield.setBorder(border);
            // Tetap set false agar sudut luar transparan
            textfield.setOpaque(false); 
            textfield.setSelectionColor(Color.BLUE);
            textfield.setSelectedTextColor(Color.WHITE);
            
            textfield.addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    border.setColor(Color.CYAN);
                    textfield.repaint();
                }

                @Override
                public void focusLost(FocusEvent e) {
                    border.setColor(Color.BLACK);
                    textfield.repaint();
                }
            });
        }

        @Override
        protected void paintBackground(Graphics g) {
            // HAPUS pengecekan if(textfield.isOpaque())
            // Kita harus menggambar manual background rounded-nya
            
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // 1. Ambil warna background textfield (biasanya putih)
            g2.setColor(textfield.getBackground());
            
            // 2. PENTING: Gunakan fillRoundRect (isi), BUKAN drawRoundRect (garis)
            // Ini akan mengisi kotak dengan warna putih solid
            g2.fillRoundRect(0, 0, textfield.getWidth(), textfield.getHeight(), round, round);
            
            g2.dispose();
        }

        private class Border extends EmptyBorder {

            private Color focusColor = Color.CYAN;
            private Color color = Color.BLACK;
            private int round;

            public void setFocusColor(Color focusColor) {
                this.focusColor = focusColor;
            }

            public void setColor(Color color) {
                this.color = color;
            }

            public void setRound(int round) {
                this.round = round;
            }

            public Border(int border) {
                super(border, border, border, border);
            }

            public Border() {
                this(5);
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
                
                // Menggambar garis tepi di atas background yang sudah di-fill tadi
                g2.drawRoundRect(x, y, width - 1, height - 1, round, round);
                g2.dispose();
            }
        }
    }
}