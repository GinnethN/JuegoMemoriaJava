package administracion.modelo;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class RegistroPuntuacion {

    private String nickname;
    private int tiempoLogrado;
    private int puntajeTotal;
    private String nivel;
    private LocalDateTime fecha;

    //Constructor registrar la puntuación
    public RegistroPuntuacion(String nickname, int tiempoLogrado, int puntajeTotal, String nivel){
        this.nickname = nickname;
        this.tiempoLogrado = tiempoLogrado;
        this.puntajeTotal = puntajeTotal;
        this.nivel = nivel;
        this.fecha = LocalDateTime.now();
    }
}
