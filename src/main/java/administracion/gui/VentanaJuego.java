package administracion.gui;

import administracion.datos.GestorRecursos;
import administracion.logica.MotorJuego;
import administracion.modelo.ConfiguracionDificultad;
import administracion.modelo.Jugador;
import administracion.modelo.RegistroPuntuacion;
import lombok.Getter;
import lombok.Setter;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

@Getter
@Setter

public class VentanaJuego extends JFrame {
    private PanelTablero panelCartas;
    private JLabel lblTiempo;
    private JLabel lblPuntaje;
    private JLabel lblNickname;
    private JLabel lblParejas;
    private JButton btnReiniciar;
    private JButton btnContinuar;
    private JButton btnTop5;
    private MotorJuego motorJuego;
    private GestorRecursos gestor;
    private static final Color BG_MAIN = new Color(15, 25, 45);
    private static final Color BG_HUD = new Color(10, 18, 35);
    private static final Color ACENTO1 = new Color(233, 69, 96);
    private static final Color ACENTO2 = new Color(245, 166, 35);
    private static final Color VERDE = new Color(0, 200, 100);
    private static final Color TEXTO = new Color(230, 235, 255);
    private static final Color TEXTO_DIM = new Color(120, 135, 170);

    public VentanaJuego(GestorRecursos gestor, ConfiguracionDificultad config, String nickname) {
        this.gestor = gestor;

        //Instanciar el motor del juego
        this.motorJuego = new MotorJuego();

        this.motorJuego.setVentana(this);
        this.motorJuego.setDificultad(config);
        this.motorJuego.setJugador(new Jugador(nickname));

        this.setTitle("Juego de Memoria");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);// Parano cerrar la ventana principal
        this.setResizable(false);
        this.getContentPane().setBackground(BG_MAIN);
        this.construirUI();
        this.manejarAccionControles();
        this.pack();
        this.setMinimumSize(new Dimension(620, 520));
        this.setLocationRelativeTo((Component) null);
        this.setVisible(true);

        this.motorJuego.iniciarPartida();

    }

    private void construirUI() {
        this.setLayout(new BorderLayout(0, 0));
        this.add(this.construirHUD(), "North");
        this.add(this.construirCentro(), "Center");
        this.add(this.construirBotones(), "South");
    }

    private JPanel construirHUD() {
        JPanel hud = new JPanel(new FlowLayout(1, 24, 10));
        hud.setBackground(BG_HUD);
        hud.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(255, 255, 255, 20)));
        this.lblNickname = this.label("\ud83d\udc64 Jugador", ACENTO2, 14);
        this.lblTiempo = this.label("⏱ 00:00", TEXTO, 14);
        this.lblPuntaje = this.label("⭐ 0", TEXTO, 14);
        this.lblParejas = this.label("\ud83c\udccf 0/0", TEXTO, 14);
        hud.add(this.lblNickname);
        hud.add(this.sep());
        hud.add(this.lblTiempo);
        hud.add(this.sep());
        hud.add(this.lblPuntaje);
        hud.add(this.sep());
        hud.add(this.lblParejas);
        return hud;
    }

    private JPanel construirCentro() {
        this.panelCartas = new PanelTablero();
        this.panelCartas.setPreferredSize(new Dimension(560, 440));
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(BG_MAIN);
        wrapper.setBorder(new EmptyBorder(14, 14, 14, 14));
        wrapper.add(this.panelCartas, "Center");
        return wrapper;
    }

    private JPanel construirBotones() {
        JPanel panel = new JPanel(new FlowLayout(1, 14, 10));
        panel.setBackground(BG_HUD);
        panel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(255, 255, 255, 20)));
        this.btnReiniciar = this.boton("↺ Reiniciar", ACENTO1);
        this.btnContinuar = this.boton("▶ Continuar", VERDE);
        this.btnContinuar.setEnabled(false);
        this.btnTop5 = this.boton("🏆 Top 5", ACENTO1);
        btnTop5.addActionListener(e -> mostrarMejoresPuntajes());
        panel.add(this.btnReiniciar);
        panel.add(this.btnContinuar);
        panel.add(btnTop5);
        return panel;
    }

    public void notificarInicio() {
        this.motorJuego.actualizarEstado();
        this.btnContinuar.setEnabled(false);
    }

    public void manejarAccionControles() {
        this.btnReiniciar.addActionListener((e) -> {
            int op = JOptionPane.showConfirmDialog(this, "¿Deseas reiniciar la partida?", "Confirmar", 0);
            if (op == 0) {
                this.motorJuego.getJugadorActual().restaurarPuntaje();
                this.motorJuego.iniciarPartida();
            }

        });
        this.btnContinuar.addActionListener((e) -> {
            this.motorJuego.getJugadorActual().incrementarPartidas();
            this.motorJuego.iniciarPartida();
        });
    }

    public void mostrarMensajeVictoria() {
        this.btnContinuar.setEnabled(true);
        String nick = this.motorJuego.getJugadorActual().getNickname();
        int puntaje = this.motorJuego.getJugadorActual().getPuntajeAcumulado();
        int tiempo = this.motorJuego.getTiempoTranscurrido();
        JOptionPane.showMessageDialog(this, "¡Felicidades, " + nick + "! \ud83c\udfc6\nCompletaste el tablero en " + tiempo + " segundos.\nPuntaje acumulado: " + puntaje, "¡Victoria!", 1);
    }

    public void mostrarMensajeDerrota() {
        JOptionPane.showMessageDialog(this, "⏰ Se acabó el tiempo.\nPuntaje final: " + this.motorJuego.getJugadorActual().getPuntajeAcumulado(), "Derrota", 2);
    }

    private JLabel label(String texto, Color color, int size) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", 1, size));
        lbl.setForeground(color);
        return lbl;
    }

    private JLabel sep() {
        JLabel s = new JLabel("|");
        s.setForeground(TEXTO_DIM);
        return s;
    }

    private JButton boton(String texto, final Color color) {
        JButton btn = new JButton(texto) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color base = this.isEnabled() ? (this.getModel().isPressed() ? color.darker() : (this.getModel().isRollover() ? color.brighter() : color)) : new Color(60, 70, 90);
                g2.setColor(base);
                g2.fillRoundRect(0, 0, this.getWidth(), this.getHeight(), 22, 22);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Segoe UI", 1, 13));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(12));
        btn.setPreferredSize(new Dimension(150, 36));
        return btn;
    }

    public PanelTablero getPanelTablero() {
        return this.panelCartas;
    }

    private void mostrarMejoresPuntajes() {

        java.util.List<RegistroPuntuacion> lista = gestor.getListaMejorPuntuacion();

        if (lista == null || lista.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aún no hay récords registrados.", "🏆 Salón de la Fama", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        //Ordenamos de mayor a menor puntaje
        lista.sort((j1, j2) -> Integer.compare(j2.getPuntajeTotal(), j1.getPuntajeTotal()));

        // Construir el mensaje
        StringBuilder sb = new StringBuilder("     🏆 TABLA DE POSICIONES 🏆\n\n");
        int limite = Math.min(lista.size(), 5);

        for (int i = 0; i < limite; i++) {
            RegistroPuntuacion registro = lista.get(i);
            sb.append((i + 1)).append(". ")
                    .append(registro.getNickname()) // Asegúrate que RegistroPuntuacion tenga este método
                    .append(" - ")
                    .append(registro.getPuntajeTotal()) // Y este también
                    .append(" pts\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString(), "Mejores Puntajes", JOptionPane.PLAIN_MESSAGE);
    }


    public JLabel getLblTiempo() {
        return this.lblTiempo;
    }

    public JLabel getLblPuntaje() {
        return this.lblPuntaje;
    }

    public JLabel getLblNickname() {
        return this.lblNickname;
    }

    public JLabel getLblParejas() {
        return this.lblParejas;
    }

}

