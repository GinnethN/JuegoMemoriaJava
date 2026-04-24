package administracion.gui;

import javax.swing.*;
import java.awt.*;

public class VerImg extends JDialog {
    private JLabel visualizador;

    public VerImg(Frame padre, boolean modal, String rutaImagen){
        super(padre,modal);//Conecta ventana principal
        setTitle("Visualizador imagenes");
        setSize(300, 400);
        setLayout(new BorderLayout());
        setLocationRelativeTo(padre);

        inicializarComponentes(rutaImagen);
    }

    private void inicializarComponentes(String ruta){
        visualizador = new JLabel();
        visualizador.setHorizontalAlignment(SwingConstants.CENTER);

        //Icono con la ruta
        ImageIcon icono = new ImageIcon(ruta);
        //Para escalar imagenes
        Image imgEscalada = icono.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        visualizador.setIcon(new ImageIcon(imgEscalada));

        add(visualizador, BorderLayout.CENTER);

        // Para cerrar el visualizador
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnCerrar.setBackground(new java.awt.Color(39, 75, 199)); // Fondo boton
        btnCerrar.setForeground(java.awt.Color.WHITE);
        btnCerrar.setBorderPainted(false); // Para quitar el borde gris
        btnCerrar.setBounds(150, 180, 100, 40);

        //Evento:
        btnCerrar.addActionListener(e -> dispose());
        add(btnCerrar, BorderLayout.SOUTH);
    }


}
