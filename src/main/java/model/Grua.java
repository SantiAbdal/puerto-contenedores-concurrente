package model;

public class Grua {
    private final String id;
    private final String nombre;
    private Estado estado;

    public Grua(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.estado = Estado.DISPONIBLE;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return String.format("Grua[id=%s, nombre=%s, estado=%s]", id, nombre, estado);
    }
}