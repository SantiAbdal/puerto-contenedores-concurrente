package concurrency;

import model.Contenedor;
import repository.Almacen;
import ui.PuertoUI;

public class CamionThreadUI implements Runnable {

    private final String id;
    private final Almacen almacen;
    private final int contenedoresARetirar;
    private final PuertoUI ui;

    public CamionThreadUI(String id, Almacen almacen, int contenedoresARetirar, PuertoUI ui) {
        this.id = id;
        this.almacen = almacen;
        this.contenedoresARetirar = contenedoresARetirar;
        this.ui = ui;
    }

    @Override
    public void run() {
        try {
            ui.actualizarCamion(id, "TRABAJANDO");
            for (int i = 0; i < contenedoresARetirar; i++) {
                Contenedor contenedor = almacen.retirar();
                ui.actualizarAlmacen(almacen.getOcupacion(), almacen.getCapacidadMaxima());
                ui.log("[CAMION " + id + "] Retiro " + contenedor.getId() + ", viajando al destino...");
                ui.actualizarCamion(id, "VIAJANDO");
                Thread.sleep(800);
                ui.actualizarCamion(id, "ESPERANDO");
            }
            ui.actualizarCamion(id, "TERMINADO");
            ui.log("[CAMION " + id + "] Termino su turno");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            ui.log("[ERROR] Camion " + id + " interrumpido");
        }
    }
}