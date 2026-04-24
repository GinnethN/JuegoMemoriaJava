package administracion.gui;

import administracion.datos.GestorRecursos;
import administracion.modelo.ConfiguracionDificultad;
import lombok.Getter;
import lombok.Setter;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private JLabel tituloPrincipal;
    private JButton configurarJuego;
    private JButton jugar;
    private GestorRecursos gestor = new GestorRecursos();//Instanciar el gestor

    public VentanaPrincipal() {
        setTitle("Juego de memoria");
        setSize(400, 400);
        setLayout(null);
        gestor.cargarConfiguraciones(); //Aqui cargamos los niveles
        this.getContentPane().setBackground(new Color(10, 18, 35));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inicializarComponentes();

    }

    public void inicializarComponentes() {
        //Titulo Principal:
        tituloPrincipal = new JLabel();
        tituloPrincipal.setFont(new java.awt.Font("Segoe UI", 1, 24));
        tituloPrincipal.setForeground(new java.awt.Color(204, 0, 0));
        tituloPrincipal.setText("Juego de parejas");
        tituloPrincipal.setForeground(new java.awt.Color(255, 255, 255)); // Color texto
        tituloPrincipal.setHorizontalAlignment(SwingConstants.CENTER); // Centra el texto dentro del JLabel
        tituloPrincipal.setBounds(40, 90, 300, 40);
        getContentPane().add(tituloPrincipal);

        //Btn configurar juego:
        configurarJuego = new JButton("Configurar juego");
        configurarJuego.setFont(new java.awt.Font("Segoe UI", 1, 18));
        configurarJuego.setBackground(new java.awt.Color(233, 69, 96)); // Fondo boton
        configurarJuego.setForeground(java.awt.Color.WHITE);
        configurarJuego.setBorderPainted(false); // Para quitar el borde gris

        getContentPane().add(configurarJuego);
        configurarJuego.setBounds(75, 145, 240, 40);

        //Evento configuracion:
        configurarJuego.addActionListener(e -> {
            new VentanaConfig(gestor).setVisible(true);
        });

        //Btn jugar:
        jugar = new JButton("Jugar");
        jugar.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jugar.setBackground(new java.awt.Color(245, 166, 35)); // Fondo boton
        jugar.setForeground(java.awt.Color.WHITE);
        jugar.setBorderPainted(false); // Para quitar el borde gris

        getContentPane().add(jugar);
        jugar.setBounds(75, 200, 240, 40);

        //Evento boton jugar:
        jugar.addActionListener(e -> {
            // SACAMOS LA INFO QUE SE GUARDÓ EN LA OTRA VENTANA
            ConfiguracionDificultad config = gestor.getConfiguracionActual();
            String nick = gestor.getNicknameActual();

            if (config != null && nick != null && !nick.isEmpty()) {
                // Para Abrir el juego
                new VentanaJuego(gestor, config, nick).setVisible(true);
            } else {
                //Avisarle al usuario que debe configurar el juego
                JOptionPane.showMessageDialog(this, "Primero ve a 'Configurar juego'");
            }
            getContentPane().add(jugar);
        });
    }

    //Para visualizar la ventana
    public static void main(String[] args) {

        try {
            // Redodea automaticamente
            UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
            // OPCIONAL: Para redondear los botones específicamente
            UIManager.put( "Button.arc", 20 );
        } catch (Exception ex) {
            System.err.println("Fallo al cargar el tema");
        }

        // Ejecutar ventana
        SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });
    }
}
