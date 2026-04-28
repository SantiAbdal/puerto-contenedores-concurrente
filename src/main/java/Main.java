import service.PuertoService;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        PuertoService puerto = new PuertoService();
        puerto.iniciarConUI();
    }
}