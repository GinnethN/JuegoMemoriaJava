package administracion.gui;

import administracion.datos.Nivel;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class ventanaConfig  extends JFrame {

    private JLabel tituloVentana;
    private JLabel nickName;
    private JTextField txtNickname;
    private JLabel nivelDificultad;
    private JComboBox<Nivel> cbNivelDificultad;
    private JButton btnGuardar;

    public ventanaConfig(){
        setTitle(" ");
        setSize(400, 320);
        setLayout(null);
        //this.getContentPane().setBackground(java.awt.Color.WHITE); //Color
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        inicializarComponentes();

    }

    public void inicializarComponentes(){

        //Titulo (configuración Juego):
        tituloVentana = new JLabel();
        tituloVentana.setFont(new java.awt.Font("Segoe UI", 1, 24));
        tituloVentana.setForeground(new java.awt.Color(204, 0, 0));
        tituloVentana.setText("Configuración Juego");
        tituloVentana.setForeground(new java.awt.Color(39, 75, 199)); // Color texto
        tituloVentana.setHorizontalAlignment(SwingConstants.CENTER); // Centra el texto dentro del JLabel
        tituloVentana.setBounds(40, 10, 300, 40);
        getContentPane().add(tituloVentana);

        // Nickname:
        nickName = new JLabel();
        configurarLabel(nickName,"Nombre:", 40, 60);
        txtNickname = new JTextField();
        configurarCaja(txtNickname, " Registra un apodo", 40, 90);

        //Nivel dificultad (enum):
        nivelDificultad = new JLabel();
        configurarLabel(nivelDificultad,"Nivel dificultad:", 40, 130);
        cbNivelDificultad = new JComboBox<>(Nivel.values());
        cbNivelDificultad.setBounds(40, 160, 300, 30);
        cbNivelDificultad.setBackground(Color.WHITE);
        cbNivelDificultad.setForeground(new java.awt.Color(39, 75, 199)); // Color texto
        cbNivelDificultad.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(cbNivelDificultad);

        //Guardar configuración:
        btnGuardar= new JButton("Guardar Configuración");
        btnGuardar.setFont(new java.awt.Font("Segoe UI", 1, 15));
        btnGuardar.setBackground(new java.awt.Color(39, 75, 199)); // Fondo boton
        btnGuardar.setForeground(java.awt.Color.WHITE);
        btnGuardar.setBorderPainted(false); // Para quitar el borde gris

        getContentPane().add(btnGuardar);
        btnGuardar.setBounds(90, 210, 200, 35);

        btnGuardar.addActionListener(e ->{

            String nombre = txtNickname.getText();
            Object nivel = cbNivelDificultad.getSelectedItem();

            if (nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Error: El nombre no puede estar vacío.");
            }
            else if (nombre.equals(" Registra un apodo")) {
                JOptionPane.showMessageDialog(this, "Error: Debes colocar un apodo.");
            }
            else {
                JOptionPane.showMessageDialog(this, "¡Datos guardados!");
                this.dispose(); // Cierra la ventana actual
            }
        });

    }


    private void configurarLabel(JLabel label, String texto, int x, int y){
        label.setFont(new java.awt.Font("Segoe UI", 1, 16));
        label.setText(texto);
        label.setForeground(new java.awt.Color(39, 75, 199));
        label.setBounds(x, y, 150, 30);
        getContentPane().add(label);
    }

    private void configurarCaja(JTextField caja, String placeholder, int x, int y) {
        caja.setFont(new java.awt.Font("Segoe UI", Font.BOLD,  14));
        caja.setForeground(java.awt.Color.GRAY);
        caja.setBounds(x, y, 300, 30);
        // Margen texto en la caja:
        javax.swing.border.Border margen = BorderFactory.createEmptyBorder(0, 10, 0, 0);
        javax.swing.border.Border linea = new LineBorder(new java.awt.Color(39, 75, 199), 1);
        caja.setBorder(BorderFactory.createCompoundBorder(linea, margen));

        configurarPlaceholder(caja, placeholder);
        getContentPane().add(caja);
    }

    private void configurarPlaceholder(JTextField cajaTexto, String texto) {
        cajaTexto.setText(texto);
        cajaTexto.setForeground(Color.GRAY);

        cajaTexto.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (cajaTexto.getText().equals(texto)) {
                    cajaTexto.setText("");
                    cajaTexto.setForeground(new Color(39, 75, 199)); //Color texto
                }
            }
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (cajaTexto.getText().isEmpty()) {
                    cajaTexto.setText(texto);
                    cajaTexto.setForeground(Color.GRAY);
                }
            }
        });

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
            new ventanaConfig().setVisible(true);
        });
    }
}
