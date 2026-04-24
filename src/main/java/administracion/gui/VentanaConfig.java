package administracion.gui;

import administracion.datos.GestorRecursos;
import administracion.datos.Nivel;
import administracion.modelo.ConfiguracionDificultad;
import administracion.modelo.RecursosCarta;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;

public class VentanaConfig extends JFrame {

    private JLabel tituloVentana;
    private JLabel nickName;
    private JTextField txtNickname;
    private JLabel nivelDificultad;
    private JComboBox<Nivel> cbNivelDificultad;
    private JButton btnGuardar;
    private JButton btnCargarImg;
    private JLabel lblEstadosImg;
    private GestorRecursos gestor;

    public VentanaConfig(GestorRecursos gestorRecibido){
        setTitle(" ");
        setSize(400, 400);
        setLayout(null);
        this.getContentPane().setBackground(new Color(10, 18, 35));
        this.gestor = gestorRecibido;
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
        tituloVentana.setForeground(new java.awt.Color(255, 255, 255)); // Color texto
        tituloVentana.setHorizontalAlignment(SwingConstants.CENTER); // Centra el texto dentro del JLabel
        tituloVentana.setBounds(40, 10, 300, 40);
        getContentPane().add(tituloVentana);

        // Nickname:
        nickName = new JLabel();
        configurarLabel(nickName,"Nombre:", 40, 60);
        txtNickname = new JTextField();
        configurarCaja(txtNickname, " Registra un nombre", 40, 90);

        //Nivel dificultad (enum):
        nivelDificultad = new JLabel();
        configurarLabel(nivelDificultad,"Nivel dificultad:", 40, 130);
        cbNivelDificultad = new JComboBox<>(Nivel.values());
        cbNivelDificultad.setBounds(40, 160, 300, 30);
        cbNivelDificultad.setBackground(Color.WHITE);
        cbNivelDificultad.setForeground(new java.awt.Color(10, 18, 35)); // Color texto
        cbNivelDificultad.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(cbNivelDificultad);

        // Botón para cargar fotos
        btnCargarImg = new JButton(" Cargar imágenes");
        btnCargarImg.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnCargarImg.setBackground(new java.awt.Color(245, 166, 35));
        btnCargarImg.setForeground(java.awt.Color.WHITE);
        btnCargarImg.setBorderPainted(false);
        btnCargarImg.setBounds(90, 220, 200, 35);
        getContentPane().add(btnCargarImg);

        //Mostrar cuantas fotos hay
        lblEstadosImg = new JLabel("Fotos cargadas: 0");
        lblEstadosImg.setFont(new Font("Segoe UI", 0, 12));
        lblEstadosImg.setForeground(Color.GRAY);
        lblEstadosImg.setBounds(150, 260, 300, 20);
        getContentPane().add(lblEstadosImg);

        // EVENTO: Abrir la ventana de selección de imágenes
        btnCargarImg.addActionListener(e -> {
            abrirSelectorImagenes();
        });

        //Guardar configuración:
        btnGuardar= new JButton("Guardar Configuración");
        btnGuardar.setFont(new java.awt.Font("Segoe UI", 1, 15));
        btnGuardar.setBackground(new java.awt.Color(39, 75, 199)); // Fondo boton
        btnGuardar.setForeground(java.awt.Color.WHITE);
        btnGuardar.setBorderPainted(false); // Para quitar el borde gris

        getContentPane().add(btnGuardar);
        btnGuardar.setBounds(90, 290, 200, 35);

        btnGuardar.addActionListener(e ->{

            //Para obtener los datos de la interfaz
            String nombre = txtNickname.getText().trim();
            Object nivel = (Nivel) cbNivelDificultad.getSelectedItem();

            if (nombre.isEmpty() || nombre.equals("Registra un nombre")) {
                JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío.", "Aviso", JOptionPane.WARNING_MESSAGE);
                txtNickname.requestFocus();
                return;
            }
            //Busca la información en el gestor
            Nivel nivelSeleccionado = (Nivel) cbNivelDificultad.getSelectedItem();
            ConfiguracionDificultad seleccionada = gestor.obtenerConfiguracionPorNivel(nivelSeleccionado);

            if (seleccionada != null) {
                //Para guardar los datos en el gestor
                gestor.setNicknameActual(nombre);
                gestor.setConfiguracionActual(seleccionada);

                JOptionPane.showMessageDialog(this, "¡Configuración guardada con éxito!");

               //Para cerrar la ventana de configuración
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error: No se encontró la configuración para este nivel.");
            }

        });

    }


    private void configurarLabel(JLabel label, String texto, int x, int y){
        label.setFont(new java.awt.Font("Segoe UI", 1, 16));
        label.setText(texto);
        label.setForeground(new java.awt.Color(255, 255, 255));
        label.setBounds(x, y, 150, 30);
        getContentPane().add(label);
    }

    private void configurarCaja(JTextField caja, String placeholder, int x, int y) {
        caja.setFont(new java.awt.Font("Segoe UI", Font.BOLD,  14));
        caja.setForeground(java.awt.Color.GRAY);
        caja.setBounds(x, y, 300, 30);
        // Margen texto en la caja:
        javax.swing.border.Border margen = BorderFactory.createEmptyBorder(0, 10, 0, 0);
        javax.swing.border.Border linea = new LineBorder(new java.awt.Color(10, 18, 35), 1);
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

    private void abrirSelectorImagenes() {
        JFileChooser buscador = new JFileChooser();
        FileNameExtensionFilter filtro = new FileNameExtensionFilter("Imágenes JPG & PNG", "jpg", "png");
        buscador.setFileFilter(filtro);

        // Permitir seleccionar varios archivos de una vez (opcional pero recomendado)
        buscador.setMultiSelectionEnabled(true);

        int resultado = buscador.showOpenDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            File[] archivos = buscador.getSelectedFiles();

            for (File archivo : archivos) {
                int nuevoId = gestor.getListaImagenes().size() + 1;
                RecursosCarta nueva = new RecursosCarta(nuevoId, archivo.getAbsolutePath(), archivo.getName());

                if (nueva.validarArchivo()) {
                    gestor.agregarImagen(nueva);
                }
            }

            // Actualizar para que el usuario veo que si cargaron
            lblEstadosImg.setText("Fotos cargadas: " + gestor.getListaImagenes().size());
            lblEstadosImg.setForeground(new Color(0, 150, 0)); // Color verde de éxito
        }
    }

    private void seleccionarGuardaImg(){

    }
}
