package concurrency;

import model.Barco;
import model.Contenedor;
import model.Grua;
import repository.Almacen;
import repository.Muelle;

import java.util.concurrent.ExecutorService;

public class BarcoThread implements Runnable {

    private final Barco barco;
    private final Muelle muelle;
    private final Almacen almacen;
    private final ExecutorService poolGruas;

    public BarcoThread(Barco barco, Muelle muelle, Almacen almacen, ExecutorService poolGruas) {
        this.barco = barco;
        this.muelle = muelle;
        this.almacen = almacen;
        this.poolGruas = poolGruas;
    }

    @Override
    public void run() {
        try {
            muelle.ocuparLugar(barco.getNombre());

            for (Contenedor contenedor : barco.getContenedores()) {
                poolGruas.submit(new GruaWorker(contenedor, almacen));
            }

            muelle.liberarLugar(barco.getNombre());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.printf("[ERROR] %s fue interrumpido%n", barco.getNombre());
        }
    }
}