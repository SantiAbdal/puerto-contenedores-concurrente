package concurrency;

import model.Contenedor;
import repository.Almacen;
import ui.PuertoUI;

public class GruaWorkerUI implements Runnable {

    private final Contenedor contenedor;
    private final Almacen almacen;
    private final PuertoUI ui;

    public GruaWorkerUI(Contenedor contenedor, Almacen almacen, PuertoUI ui) {
        this.contenedor = contenedor;
        this.almacen = almacen;
        this.ui = ui;
    }

    @Override
    public void run() {
        try {
            String nombreHilo = Thread.currentThread().getName();
            ui.log("[GRUA - " + nombreHilo + "] Descargando " + contenedor.getId() + "...");

            Thread.sleep(500);

            almacen.depositar(contenedor);
            ui.actualizarAlmacen(almacen.getOcupacion(), almacen.getCapacidadMaxima());
            ui.log("[ALMACEN] Depositado " + contenedor.getId() +
                    " (ocupacion: " + almacen.getOcupacion() + "/" + almacen.getCapacidadMaxima() + ")");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            ui.log("[ERROR] Grua interrumpida al descargar " + contenedor.getId());
        }
    }
}