package concurrency;

import model.Contenedor;
import model.Grua;
import repository.Almacen;

public class GruaWorker implements Runnable {

    private final Contenedor contenedor;
    private final Almacen almacen;

    public GruaWorker(Contenedor contenedor, Almacen almacen) {
        this.contenedor = contenedor;
        this.almacen = almacen;
    }

    @Override
    public void run() {
        try {
            String nombreHilo = Thread.currentThread().getName();
            System.out.printf("[GRUA - %s] Descargando %s...%n", nombreHilo, contenedor.getId());

            Thread.sleep(500);

            almacen.depositar(contenedor);

            System.out.printf("[GRUA - %s] Descarga de %s completada%n", nombreHilo, contenedor.getId());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.printf("[ERROR] Grua interrumpida al descargar %s%n", contenedor.getId());
        }
    }
}