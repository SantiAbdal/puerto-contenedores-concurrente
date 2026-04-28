package service;

import concurrency.BarcoThreadUI;
import concurrency.CamionThreadUI;
import model.Barco;
import model.Contenedor;
import concurrency.BarcoThread;
import concurrency.CamionThread;
import repository.Almacen;
import repository.Muelle;
import ui.PuertoUI;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class PuertoService {

    private static final int CANTIDAD_BARCOS = 5;
    private static final int CAPACIDAD_MUELLE = 2;
    private static final int CANTIDAD_GRUAS = 3;
    private static final int CONTENEDORES_POR_BARCO = 5;
    private static final int CAPACIDAD_ALMACEN = 10;
    private static final int CANTIDAD_CAMIONES = 3;

    private final Muelle muelle;
    private final Almacen almacen;
    private final ExecutorService poolGruas;

    public PuertoService() {
        this.muelle = new Muelle(CAPACIDAD_MUELLE);
        this.almacen = new Almacen(CAPACIDAD_ALMACEN);
        this.poolGruas = Executors.newFixedThreadPool(CANTIDAD_GRUAS);
    }

    public void iniciar() throws InterruptedException {
        System.out.println("=== SIMULACION PUERTO DE CONTENEDORES ===\n");

        List<Barco> barcos = crearBarcos();
        ExecutorService poolBarcos = Executors.newFixedThreadPool(CANTIDAD_BARCOS);
        ExecutorService poolCamiones = Executors.newFixedThreadPool(CANTIDAD_CAMIONES);

        int contenedoresTotales = CANTIDAD_BARCOS * CONTENEDORES_POR_BARCO;
        int base = contenedoresTotales / CANTIDAD_CAMIONES;
        int resto = contenedoresTotales % CANTIDAD_CAMIONES;

        for (int i = 0; i < CANTIDAD_CAMIONES; i++) {
            int carga = (i < resto) ? base + 1 : base;
            poolCamiones.submit(new CamionThread("C" + (i + 1), almacen, carga));
        }

        for (Barco barco : barcos) {
            poolBarcos.submit(new BarcoThread(barco, muelle, almacen, poolGruas));
        }

        poolBarcos.shutdown();
        poolBarcos.awaitTermination(2, TimeUnit.MINUTES);

        poolGruas.shutdown();
        poolGruas.awaitTermination(2, TimeUnit.MINUTES);

        poolCamiones.shutdown();
        poolCamiones.awaitTermination(2, TimeUnit.MINUTES);

        System.out.println("\n=== SIMULACION FINALIZADA ===");
        System.out.printf("Contenedores restantes en almacen: %d%n", almacen.getOcupacion());
    }

    private List<Barco> crearBarcos() {
        List<Barco> barcos = new ArrayList<>();
        String[] tipos = {"SECO", "REFRIGERADO", "PELIGROSO"};

        for (int i = 1; i <= CANTIDAD_BARCOS; i++) {
            List<Contenedor> contenedores = new ArrayList<>();
            for (int j = 1; j <= CONTENEDORES_POR_BARCO; j++) {
                String tipo = tipos[(j - 1) % tipos.length];
                contenedores.add(new Contenedor(
                        String.format("CONT-%d%02d", i, j),
                        tipo,
                        Math.round((10 + Math.random() * 20) * 10.0) / 10.0
                ));
            }
            barcos.add(new Barco("B" + i, "Barco-" + i, contenedores));
        }
        return barcos;
    }
    public void iniciarConUI() throws InterruptedException {
        PuertoUI ui = new PuertoUI(CAPACIDAD_MUELLE, CAPACIDAD_ALMACEN, CANTIDAD_GRUAS, CANTIDAD_CAMIONES);
        ui.log("=== SIMULACION PUERTO DE CONTENEDORES ===");

        List<Barco> barcos = crearBarcos();
        ExecutorService poolBarcos = Executors.newFixedThreadPool(CANTIDAD_BARCOS);
        ExecutorService poolCamiones = Executors.newFixedThreadPool(CANTIDAD_CAMIONES);

        int contenedoresTotales = CANTIDAD_BARCOS * CONTENEDORES_POR_BARCO;
        int base = contenedoresTotales / CANTIDAD_CAMIONES;
        int resto = contenedoresTotales % CANTIDAD_CAMIONES;

        for (int i = 0; i < CANTIDAD_CAMIONES; i++) {
            int carga = (i < resto) ? base + 1 : base;
            poolCamiones.submit(new CamionThreadUI("C" + (i + 1), almacen, carga, ui));
        }

        for (Barco barco : barcos) {
            ui.actualizarBarco(barco.getNombre(), "ESPERANDO");
            poolBarcos.submit(new BarcoThreadUI(barco, muelle, almacen, poolGruas, ui));
            Thread.sleep(500); // delay entre barcos
        }

        poolBarcos.shutdown();
        poolBarcos.awaitTermination(2, TimeUnit.MINUTES);

        poolGruas.shutdown();
        poolGruas.awaitTermination(2, TimeUnit.MINUTES);

        poolCamiones.shutdown();
        poolCamiones.awaitTermination(2, TimeUnit.MINUTES);

        ui.log("\n=== SIMULACION FINALIZADA ===");
        ui.log("Contenedores restantes en almacen: " + almacen.getOcupacion());
    }
}