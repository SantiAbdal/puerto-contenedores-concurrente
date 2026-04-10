package model;

public class Contenedor {

    private final String id;
    private final String tipo;
    private final double pesoToneladas;

    public Contenedor(String id, String tipo, double pesoToneladas) {
        this.id = id;
        this.tipo = tipo;
        this.pesoToneladas = pesoToneladas;
    }

    public String getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public double getPesoToneladas() {
        return pesoToneladas;
    }

    @Override
    public String toString() {
        return String.format("Contenedor[id=%s, tipo=%s, peso=%.1ft]", id, tipo, pesoToneladas);
    }
}