package administracion.gui;

import javax.swing.*;

public class ventanaPrincipal extends JFrame{

    private JLabel tituloPrincipal;
    private JButton configurarJuego;
    private JButton jugar;

    public ventanaPrincipal(){
        setTitle(" ");
        setSize(400, 250);
        setLayout(null);
        //this.getContentPane().setBackground(java.awt.Color.WHITE); //Color
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        inicializarComponentes();

    }

    public void inicializarComponentes(){
        //Titulo Principal:
        tituloPrincipal = new JLabel();
        tituloPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 24));
        tituloPrincipal.setForeground(new java.awt.Color(204, 0, 0));
        tituloPrincipal.setText("Juego de parejas");
        tituloPrincipal.setForeground(new java.awt.Color(39, 75, 199)); // Color texto
        tituloPrincipal.setHorizontalAlignment(SwingConstants.CENTER); // Centra el texto dentro del JLabel
        tituloPrincipal.setBounds(40, 10, 300, 40);
        getContentPane().add(tituloPrincipal);

        //Btn configurar juego:
        configurarJuego= new JButton("Configurar juego");
        configurarJuego.setFont(new java.awt.Font("Segoe UI", 1, 18));
        configurarJuego.setBackground(new java.awt.Color(39, 75, 199)); // Fondo boton
        configurarJuego.setForeground(java.awt.Color.WHITE);
        configurarJuego.setBorderPainted(false); // Para quitar el borde gris

        getContentPane().add(configurarJuego);
        configurarJuego.setBounds(75, 70, 240, 40);

        //Evento configuracion:
        configurarJuego.addActionListener(e ->{
            ventanaConfig vconfig = new ventanaConfig();
            vconfig.setVisible(true);
        });


        //Btn jugar:
        configurarJuego= new JButton("Jugar");
        configurarJuego.setFont(new java.awt.Font("Segoe UI", 1, 18));
        configurarJuego.setBackground(new java.awt.Color(39, 75, 199)); // Fondo boton
        configurarJuego.setForeground(java.awt.Color.WHITE);
        configurarJuego.setBorderPainted(false); // Para quitar el borde gris

        getContentPane().add(configurarJuego);
        configurarJuego.setBounds(75, 130, 240, 40);
    }


    public static void main(String[] args) {

        try {
            // Esto pone el tema moderno y redondea todo automáticamente
            UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
            // OPCIONAL: Para redondear los botones específicamente
            UIManager.put( "Button.arc", 20 );
        } catch (Exception ex) {
            System.err.println("Fallo al cargar el tema");
        }

        // Ejecutar ventana
        SwingUtilities.invokeLater(() -> {
            new ventanaPrincipal().setVisible(true);
        });
    }
}
