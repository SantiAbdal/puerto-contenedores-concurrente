package concurrency;

import model.Barco;
import model.Contenedor;
import repository.Almacen;
import repository.Muelle;
import ui.PuertoUI;

import java.util.concurrent.ExecutorService;

public class BarcoThreadUI implements Runnable {

    private final Barco barco;
    private final Muelle muelle;
    private final Almacen almacen;
    private final ExecutorService poolGruas;
    private final PuertoUI ui;

    public BarcoThreadUI(Barco barco, Muelle muelle, Almacen almacen, ExecutorService poolGruas, PuertoUI ui) {
        this.barco = barco;
        this.muelle = muelle;
        this.almacen = almacen;
        this.poolGruas = poolGruas;
        this.ui = ui;
    }

    @Override
    public void run() {
        try {
            ui.actualizarBarco(barco.getNombre(), "ESPERANDO MUELLE");
            ui.log("[MUELLE] " + barco.getNombre() + " esperando lugar");

            muelle.ocuparLugar(barco.getNombre());
            ui.ocuparLugarMuelle(barco.getNombre());
            ui.actualizarBarco(barco.getNombre(), "ATRACADO");
            ui.log("[MUELLE] " + barco.getNombre() + " atraco en el muelle");

            for (Contenedor contenedor : barco.getContenedores()) {
                poolGruas.submit(new GruaWorkerUI(contenedor, almacen, ui));
            }

            muelle.liberarLugar(barco.getNombre());
            ui.liberarLugarMuelle(barco.getNombre());
            ui.actualizarBarco(barco.getNombre(), "DESCARGADO");
            ui.log("[MUELLE] " + barco.getNombre() + " abandono el muelle");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            ui.log("[ERROR] " + barco.getNombre() + " fue interrumpido");
        }
    }
}