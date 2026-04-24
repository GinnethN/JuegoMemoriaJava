package administracion.modelo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Jugador {
    private String nickname;
    private int puntajeAcumulado;
    private int partidasConsecutivas;

    public Jugador(String nickname) {
        this.nickname = nickname;
        this.puntajeAcumulado = 0;
        this.partidasConsecutivas = 0;
    }

    public void restaurarPuntaje() {
        this.puntajeAcumulado = 0;
        this.partidasConsecutivas = 0;
    }

    public void sumarPuntaje(int puntos) {
        if (puntos > 0) {
            this.puntajeAcumulado += puntos;
        }

    }

    public void incrementarPartidas() {
        ++this.partidasConsecutivas;
    }

    public String getNickname() {
        return this.nickname;
    }

    public int getPuntajeAcumulado() {
        return this.puntajeAcumulado;
    }

    public int getPartidasConsecutivas() {
        return this.partidasConsecutivas;
    }
}

