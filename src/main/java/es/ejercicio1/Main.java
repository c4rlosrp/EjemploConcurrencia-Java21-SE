package es.ejercicio1;

/**
 * @author manana
 **///TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        String bold = "\u001B[1m";
        String reset = "\u001B[0m";

        Meta meta = new Meta();

        CamellosThread ct1 = new CamellosThread("Hermes", meta);
        CamellosThread ct2 = new CamellosThread("Terremoto", meta);
        Thread cr1 = new Thread(new CamellosRunnable("Pastillas", meta));
        Thread cr2 = new Thread(new CamellosRunnable("Flor", meta));

        System.out.println(bold + "Señoras y señores la carrera acaba de comezar!!!" + reset);
        ct1.start();
        ct2.start();
        cr1.start();
        cr2.start();


        ct1.join();
        ct2.join();
        cr1.join();
        cr2.join();
        System.out.println("La carrera terminó, menuda carrera!!!");
    }
}