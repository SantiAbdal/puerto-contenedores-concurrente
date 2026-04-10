package repository;

import java.util.concurrent.Semaphore;

public class Muelle {

    private final int lugaresDisponibles;
    private final Semaphore semaforo;

    public Muelle(int lugaresDisponibles) {
        this.lugaresDisponibles = lugaresDisponibles;
        this.semaforo = new Semaphore(lugaresDisponibles, true);
    }

    public void ocuparLugar(String nombreBarco) throws InterruptedException {
        System.out.printf("[MUELLE] %s esperando lugar (%d/%d ocupados)%n",
                nombreBarco, lugaresOcupados(), lugaresDisponibles);
        semaforo.acquire();
        System.out.printf("[MUELLE] %s atraco en el muelle%n", nombreBarco);
    }

    public void liberarLugar(String nombreBarco) {
        semaforo.release();
        System.out.printf("[MUELLE] %s abandono el muelle (%d/%d ocupados)%n",
                nombreBarco, lugaresOcupados(), lugaresDisponibles);
    }

    public int lugaresOcupados() {
        return lugaresDisponibles - semaforo.availablePermits();
    }
}