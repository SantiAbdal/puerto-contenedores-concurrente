package repository;

import model.Contenedor;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Almacen {

    private final int capacidadMaxima;
    private final BlockingQueue<Contenedor> contenedores;

    public Almacen(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
        this.contenedores = new ArrayBlockingQueue<>(capacidadMaxima);
    }

    public void depositar(Contenedor contenedor) throws InterruptedException {
        System.out.printf("[ALMACEN] Grua esperando depositar %s (ocupacion: %d/%d)%n",
                contenedor.getId(), contenedores.size(), capacidadMaxima);
        contenedores.put(contenedor);
        System.out.printf("[ALMACEN] Depositado %s (ocupacion: %d/%d)%n",
                contenedor.getId(), contenedores.size(), capacidadMaxima);
    }

    public Contenedor retirar() throws InterruptedException {
        Contenedor contenedor = contenedores.take();
        System.out.printf("[ALMACEN] Camion retiro %s (ocupacion: %d/%d)%n",
                contenedor.getId(), contenedores.size(), capacidadMaxima);
        return contenedor;
    }

    public int getOcupacion() {
        return contenedores.size();
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }
}
