package co.edu.univalle.poe.mvc.model;

import java.io.Serializable;

public class RecordJugador implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String nombre;
    private final int puntaje;

    public RecordJugador(String nombre, int puntaje) {
        this.nombre = nombre;
        this.puntaje = puntaje;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntaje() {
        return puntaje;
    }
}
