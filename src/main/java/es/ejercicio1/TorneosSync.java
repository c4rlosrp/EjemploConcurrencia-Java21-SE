package es.ejercicio1;

public class TorneosSync {
    public  static void comenzarTorneo() throws InterruptedException {

        Meta meta = new Meta();
        CamellosThread c1 = new CamellosThread("Trueno", meta);
        CamellosThread c2 = new CamellosThread("Rayo", meta);
        Thread c3 = new Thread(new CamellosRunnable("Violeta", meta));
        Thread c4 = new Thread(new CamellosRunnable("Viento", meta));

        String bold = "\u001B[1m";
        String reset = "\u001B[0m";

        System.out.println(bold + "Comienza la carrera!!!!" + reset);

        c1.start();
        c2.start();
        c3.start();
        c4.start();
        c1.join();
        c2.join();
        c3.join();
        c4.join();

        System.out.println(bold + "Carrera finalizada!!!" + reset);
    }
}
