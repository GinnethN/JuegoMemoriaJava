package administracion.gui;

import administracion.modelo.Carta;

import java.awt.Color;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

public class PanelTablero extends JPanel {
    private GridLayout disposicion = new GridLayout(0, 4, 8, 8);

    public PanelTablero() {
        this.setLayout(this.disposicion);
        this.setBackground(new Color(22, 31, 53));
        this.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
    }

    public void generarGrid(List<Carta> cartas) {
        this.removeAll();
        int total = cartas.size();
        int columnas = this.calcularColumnas(total);
        int filas = (int)Math.ceil((double)total / (double)columnas);
        this.disposicion.setColumns(columnas);
        this.disposicion.setRows(filas);

        for(Carta carta : cartas) {
            this.add(carta);
        }

        this.revalidate();
        this.repaint();
    }

    private int calcularColumnas(int total) {
        int cols = (int)Math.ceil(Math.sqrt((double)total));
        if (cols % 2 != 0) {
            ++cols;
        }

        return Math.max(2, cols);
    }
}
