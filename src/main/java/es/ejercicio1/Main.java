package es.ejercicio1;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutionException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        try {
//            TorneosSync.comenzarTorneo();
           // TorneoCached.comenzarTorneo();
            //TorneoSingle.comenzarTorneo();
//            TorneoSchedule.comenzarCarrera(0,1000, 5);
            //TorneoWorkStealing.comenzarTorneo(4,"Posicion: ");
//            TorneoVirtual.comenzarTorneo();
            CyclicBarrier barrier = new CyclicBarrier(5, () -> System.out.println("Todos preparados"));
            TorneoFixed.comenzarTorneo(5, barrier);


        } catch (InterruptedException e) {
            System.err.println("Error de sincronizacion " + e.getMessage() );

            Thread.currentThread().interrupt();
        }

    }
}