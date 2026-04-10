package concurrency;

import model.Contenedor;
import repository.Almacen;

public class CamionThread implements Runnable {

    private final String id;
    private final Almacen almacen;
    private final int contenedoresARetirar;

    public CamionThread(String id, Almacen almacen, int contenedoresARetirar) {
        this.id = id;
        this.almacen = almacen;
        this.contenedoresARetirar = contenedoresARetirar;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < contenedoresARetirar; i++) {
                Contenedor contenedor = almacen.retirar();
                System.out.printf("[CAMION %s] Retiro %s, viajando al destino...%n", id, contenedor.getId());
                Thread.sleep(800);
            }
            System.out.printf("[CAMION %s] Termino su turno%n", id);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.printf("[ERROR] Camion %s interrumpido%n", id);
        }
    }
}