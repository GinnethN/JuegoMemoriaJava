package administracion.modelo;

import java.awt.Color;
import java.awt.Cursor;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class Carta extends JButton {
    private int idPareja;
    private ImageIcon imagenFrontal;
    private ImageIcon imagenReves;
    private boolean parejaReveladas;
    private static final Color COLOR_EMPAREJADA = new Color(0, 200, 100);
    private static final Color COLOR_BORDE = new Color(60, 80, 120);

    public Carta(int idPareja, ImageIcon imagenFrontal, ImageIcon imagenReves) {
        this.idPareja = idPareja;
        this.imagenFrontal = imagenFrontal;
        this.imagenReves = imagenReves;
        this.parejaReveladas = false;
        this.setFocusPainted(false);
        this.setCursor(Cursor.getPredefinedCursor(12));
        this.setBorder(BorderFactory.createLineBorder(COLOR_BORDE, 2, true));
        this.setBackground(new Color(20, 40, 80));
        this.ocultar();
    }

    public void mostrar() {
        this.setIcon(this.imagenFrontal);
        this.setDisabledIcon(this.imagenFrontal);
        this.setEnabled(false);
    }

    public void ocultar() {
        this.setIcon(this.imagenReves);
        this.setEnabled(true);
    }

    public int getIdPareja() {
        return this.idPareja;
    }

    public boolean isParejaReveladas() {
        return this.parejaReveladas;
    }

    public void setParejaReveladas(boolean v) {
        this.parejaReveladas = v;
        if (v) {
            this.setEnabled(false);
            this.setBorder(BorderFactory.createLineBorder(COLOR_EMPAREJADA, 3, true));
        }

    }
}
