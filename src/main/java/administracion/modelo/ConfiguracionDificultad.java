package administracion.modelo;
import administracion.datos.Nivel;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ConfiguracionDificultad {

    private Nivel nombreNivel;
    private int filas;
    private int columnas;
    private int numeroParejas;
    private int tiempoLimite;
    private int puntosxPareja;

    // --- Unificación: Constantes estáticas del compañero adaptadas a tu lógica ---
    //Facil:3x4 = 12 cartas (6 parejas)
    public static final ConfiguracionDificultad FACIL = new ConfiguracionDificultad(Nivel.Facil, 3, 4, 120, 10);
    //Medio:4x5 = 20 cartas (10 parejas)
    public static final ConfiguracionDificultad MEDIO = new ConfiguracionDificultad(Nivel.Medio, 4, 5, 90, 15);
    //Dificil:5x6 = 30 cartas (15 parejas)
    public static final ConfiguracionDificultad DIFICIL = new ConfiguracionDificultad(Nivel.Dificil, 5, 6, 80, 20);
    //Extremo:5x8 = 40 cartas (20 parejas)
    public static final ConfiguracionDificultad EXTREMO = new ConfiguracionDificultad(Nivel.Medio, 5, 8, 70, 30);


    //Metodo calcula las parejas automaticamente
    public ConfiguracionDificultad(Nivel nombre, int filas, int columnas, int tiempo, int puntosxPareja){
        this.nombreNivel = nombre;
        this.filas = filas;
        this.columnas = columnas;
        this.numeroParejas = (filas*columnas) / 2;
        this.tiempoLimite = tiempo;
        this.puntosxPareja = puntosxPareja;
    }

    // Sobrescrir el toString para que los JComboBox muestre el nombre del nivel
    @Override
    public String toString() {
        return nombreNivel.toString();
    }

}
