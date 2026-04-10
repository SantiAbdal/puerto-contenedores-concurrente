package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Barco {

    private final String id;
    private final String nombre;
    private final List<Contenedor> contenedores;

    public Barco(String id, String nombre, List<Contenedor> contenedores) {
        this.id = id;
        this.nombre = nombre;
        this.contenedores = new ArrayList<>(contenedores);
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Contenedor> getContenedores() {
        return Collections.unmodifiableList(contenedores);
    }

    public int getCantidadContenedores() {
        return contenedores.size();
    }

    @Override
    public String toString() {
        return String.format("Barco[id=%s, nombre=%s, contenedores=%d]", id, nombre, contenedores.size());
    }
}