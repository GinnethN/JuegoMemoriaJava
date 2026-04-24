package administracion.logica;

import administracion.gui.VentanaJuego;
import administracion.modelo.Carta;
import administracion.modelo.ConfiguracionDificultad;
import administracion.modelo.Jugador;
import administracion.modelo.RecursosCarta;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.Timer;

public class MotorJuego {
    private Jugador jugadorActual;
    private ConfiguracionDificultad dificultadSeleccionada;
    private List<Carta> cartasEnTablero = new ArrayList();
    private Carta primeraCarta;
    private int parejasEncontradas;
    private int tiempoTranscurrido;
    private boolean tableroActivo;
    private VentanaJuego ventana;
    private Timer temporizador;
    private static final Object[][] TEMAS = new Object[][]{{new Color(220, 60, 60), "\ud83e\udd8a"}, {new Color(60, 140, 220), "\ud83d\udc19"}, {new Color(180, 60, 200), "\ud83e\udd8b"}, {new Color(50, 180, 80), "\ud83e\udd81"}, {new Color(230, 140, 30), "\ud83d\udc09"}, {new Color(30, 180, 180), "\ud83e\udd84"}, {new Color(200, 80, 120), "\ud83d\udc2c"}, {new Color(120, 180, 50), "\ud83e\udda9"}, {new Color(240, 100, 50), "\ud83c\udf3a"}, {new Color(80, 120, 220), "\ud83c\udf44"}, {new Color(160, 60, 200), "\ud83c\udf35"}, {new Color(40, 160, 100), "\ud83c\udf40"}, {new Color(220, 180, 30), "\ud83c\udf0a"}, {new Color(60, 200, 200), "⚡"}, {new Color(200, 50, 80), "\ud83d\udd25"}, {new Color(100, 100, 255), "\ud83d\udc3c"}, {new Color(255, 100, 100), "\ud83d\udc38"}, {new Color(100, 255, 100), "\ud83d\udc22"}, {new Color(255, 255, 100), "\ud83d\udc1d"}, {new Color(150, 100, 255), "\ud83d\udc3a"}};

    public void setVentana(VentanaJuego ventana) {
        this.ventana = ventana;
    }

    public void setJugador(Jugador jugador) {
        this.jugadorActual = jugador;
    }

    public void setDificultad(ConfiguracionDificultad dif) {
        this.dificultadSeleccionada = dif;
    }

    public void iniciarPartida() {
        this.parejasEncontradas = 0;
        this.tiempoTranscurrido = 0;
        this.primeraCarta = null;
        this.tableroActivo = true;
        if (this.temporizador != null && this.temporizador.isRunning()) {
            this.temporizador.stop();
        }

        List<Carta> cartas = this.obtenerImagenesAleatoriamente();
        this.cartasEnTablero = cartas;
        this.ventana.getPanelTablero().generarGrid(this.cartasEnTablero);
        this.ventana.notificarInicio();
        this.temporizador = new Timer(1000, (e) -> {
            ++this.tiempoTranscurrido;
            this.actualizarEstado();
            int limite = this.dificultadSeleccionada.getTiempoLimite();
            if (this.tiempoTranscurrido >= limite) {
                this.temporizador.stop();
                this.tableroActivo = false;
                this.bloquearTodasLasCartas();
                this.ventana.getLblTiempo().setText("¡Tiempo agotado!");
                this.ventana.mostrarMensajeDerrota();
            }

        });
        this.temporizador.start();
    }

    public List<Carta> obtenerImagenesAleatoriamente() {
        //Para obtener las imagenes desde el gestor
        List<RecursosCarta> ImagenesUsuario = ventana.getGestor().getListaImagenes();



        //Si no se pueden cargar fotos, usamos los emojis
        int n = Math.min(this.dificultadSeleccionada.getNumeroParejas(), TEMAS.length);
        List<Integer> indices = new ArrayList();

        for(int i = 0; i < TEMAS.length; ++i) {
            indices.add(i);
        }

        Collections.shuffle(indices);
        ImageIcon reves = this.generarReves();
        List<Carta> cartas = new ArrayList();

        for(int i = 0; i < n; ++i) {
            int idx = (Integer)indices.get(i);
            Color color = (Color)TEMAS[idx][0];
            String simbolo = (String)TEMAS[idx][1];
            ImageIcon frontal = this.generarFrontal(color, simbolo);
            Carta c1 = this.crearCarta(i, frontal, reves);
            Carta c2 = this.crearCarta(i, frontal, reves);
            cartas.add(c1);
            cartas.add(c2);
        }

        Collections.shuffle(cartas);
        return cartas;
    }

    private ImageIcon generarFrontal(Color fondo, String simbolo) {
        int size = this.dificultadSeleccionada == ConfiguracionDificultad.DIFICIL ? 70 : 90;
        BufferedImage img = new BufferedImage(size, size, 2);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(fondo);
        g2.fillRoundRect(0, 0, size, size, 18, 18);
        g2.setColor(new Color(255, 255, 255, 50));
        g2.fillRoundRect(4, 4, size - 8, size / 2 - 4, 14, 14);
        g2.setFont(new Font("Segoe UI Emoji", 0, size / 2));
        FontMetrics fm = g2.getFontMetrics();
        int tx = (size - fm.stringWidth(simbolo)) / 2;
        int ty = (size + fm.getAscent() - fm.getDescent()) / 2;
        g2.setColor(Color.WHITE);
        g2.drawString(simbolo, tx, ty);
        g2.dispose();
        return new ImageIcon(img);
    }

    private ImageIcon generarReves() {
        int size = this.dificultadSeleccionada == ConfiguracionDificultad.DIFICIL ? 70 : 90;
        BufferedImage img = new BufferedImage(size, size, 2);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(20, 40, 90));
        g2.fillRoundRect(0, 0, size, size, 18, 18);
        g2.setColor(new Color(255, 255, 255, 25));

        for(int x = 10; x < size; x += 12) {
            for(int y = 10; y < size; y += 12) {
                g2.fillOval(x, y, 4, 4);
            }
        }

        g2.setFont(new Font("Arial", 1, size / 3));
        g2.setColor(new Color(255, 255, 255, 100));
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString("?", (size - fm.stringWidth("?")) / 2, (size + fm.getAscent() - fm.getDescent()) / 2);
        g2.dispose();
        return new ImageIcon(img);
    }

    private Carta crearCarta(int idPareja, ImageIcon frontal, ImageIcon reves) {
        Carta carta = new Carta(idPareja, frontal, reves);
        carta.addActionListener((e) -> this.manejarClickCarta(carta));
        return carta;
    }

    private void manejarClickCarta(Carta clickeada) {
        if (this.tableroActivo && !clickeada.isParejaReveladas()) {
            if (clickeada != this.primeraCarta) {
                clickeada.mostrar();
                if (this.primeraCarta == null) {
                    this.primeraCarta = clickeada;
                } else {
                    this.bloquearTodasLasCartas();
                    Timer pausa = new Timer(800, (e) -> {
                        this.compararParejas(this.primeraCarta, clickeada);
                        this.primeraCarta = null;
                        if (this.tableroActivo) {
                            this.desbloquearCartasNoEmparejadas();
                        }

                    });
                    pausa.setRepeats(false);
                    pausa.start();
                }

            }
        }
    }

    public void compararParejas(Carta a, Carta b) {
        if (a.getIdPareja() == b.getIdPareja()) {
            a.setParejaReveladas(true);
            b.setParejaReveladas(true);
            ++this.parejasEncontradas;
            this.jugadorActual.sumarPuntaje(this.dificultadSeleccionada.getPuntosxPareja());
            this.actualizarEstado();
            if (this.parejasEncontradas == this.dificultadSeleccionada.getNumeroParejas()) {
                this.temporizador.stop();
                this.tableroActivo = false;
                this.ventana.mostrarMensajeVictoria();
            }
        } else {
            Toolkit.getDefaultToolkit().beep();
            a.ocultar();
            b.ocultar();
        }

    }

    public void actualizarEstado() {
        int restante = Math.max(0, this.dificultadSeleccionada.getTiempoLimite() - this.tiempoTranscurrido);
        this.ventana.setTitle("MODO DE JUEGO - " + this.dificultadSeleccionada.getNombreNivel());
        this.ventana.getLblTiempo().setText(String.format(" %02d:%02d", restante / 60, restante % 60));
        this.ventana.getLblPuntaje().setText("⭐ " + this.jugadorActual.getPuntajeAcumulado());
        this.ventana.getLblNickname().setText("\ud83d\udc64 " + this.jugadorActual.getNickname());
        JLabel var10000 = this.ventana.getLblParejas();
        int var10001 = this.parejasEncontradas;
        var10000.setText("\ud83c\udccf " + var10001 + "/" + this.dificultadSeleccionada.getNumeroParejas());
    }

    private void bloquearTodasLasCartas() {
        for(Carta c : this.cartasEnTablero) {
            if (!c.isParejaReveladas()) {
                c.setEnabled(false);
            }
        }

    }

    private void desbloquearCartasNoEmparejadas() {
        for(Carta c : this.cartasEnTablero) {
            if (!c.isParejaReveladas()) {
                c.setEnabled(true);
            }
        }

    }

    public Jugador getJugadorActual() {
        return this.jugadorActual;
    }

    public int getTiempoTranscurrido() {
        return this.tiempoTranscurrido;
    }
}
