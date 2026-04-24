package administracion.datos;
import administracion.modelo.ConfiguracionDificultad;
import administracion.modelo.RecursosCarta;
import administracion.modelo.RegistroPuntuacion;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class GestorRecursos {

    private List<ConfiguracionDificultad> listaNivelDificultad;
    private List<RecursosCarta> listaImagenes;
    private List<RegistroPuntuacion> listaMejorPuntuacion;
    private ConfiguracionDificultad configuracionActual;
    private String nicknameActual;

    public GestorRecursos() {
        //Inicializar las listas
        this.listaImagenes = new ArrayList<>();
        this.listaNivelDificultad = new ArrayList<>();
        this.listaMejorPuntuacion = new ArrayList<>();
    }

    //Añadir una imagen desde la ventana
    public void agregarImagen(RecursosCarta nuevaCarta) {
        this.listaImagenes.add(nuevaCarta);
    }

    //Para que la ventana obtenga la lista de imagenes
    public List<RecursosCarta> getListaImagenes() {
        return listaImagenes;
    }

    public  void cargarConfiguraciones() {
        listaNivelDificultad.add(ConfiguracionDificultad.FACIL);
        listaNivelDificultad.add(ConfiguracionDificultad.MEDIO);
        listaNivelDificultad.add(ConfiguracionDificultad.DIFICIL);
        listaNivelDificultad.add(ConfiguracionDificultad.EXTREMO);
    }


    public List<RecursosCarta> obtenerImagenesParaJuego(int parejasNecesarias) {
        // Si no hay suficientes fotos cargadas, devolvemos null o una lista vacía
        if (listaImagenes.size() < parejasNecesarias) {
            return new ArrayList<>();
        }

        // Si hay suficientes, mezclamos y devolvemos solo las necesarias
        List<RecursosCarta> copia = new ArrayList<>(listaImagenes);
        java.util.Collections.shuffle(copia);
        return copia.subList(0, parejasNecesarias);
    }

    public void agregarPuntuacion(RegistroPuntuacion nuevoRegistro) {
        this.listaMejorPuntuacion.add(nuevoRegistro);

        // Tip: Ordenar la lista para que el puntaje más alto esté arriba
        this.listaMejorPuntuacion.sort((r1, r2) -> Integer.compare(r2.getPuntajeTotal(), r1.getPuntajeTotal()));
    }

    public ConfiguracionDificultad obtenerConfiguracionPorNivel(Nivel nivelElegido) {
        for (ConfiguracionDificultad config : listaNivelDificultad) {
            if (config.getNombreNivel() == nivelElegido) {
                return config;
            }
        }
        return null;
    }


    public void guardarDatos(){}
    public void cargarDatos(){}
    public void obtenerMejorPuntuacion(){}
}
