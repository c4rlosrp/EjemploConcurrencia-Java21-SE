package es.ejercicio1;

import java.util.List;
import java.util.concurrent.*;

/**
 * @author manana
 **/
public class TorneoWorkStealing {

    public static void comenzarTorneo() throws InterruptedException, ExecutionException {

        /*
         *  Esta variante hace que los workers (trabajadores) redistribuyan las tareas pendientes
         *  en hilos disponibles para reducir los tiempos de inactividad.
         *  ForkJoinPool
         */

        Meta meta = new Meta();
        ExecutorService orquestador = Executors.newWorkStealingPool(6);

        Future<String> camel1 = orquestador.submit(new CamelloCallable("Chincheta", meta));
        Future<String> camel2 = orquestador.submit(new CamelloCallable("Panceta", meta));
        Future<String> camel3 = orquestador.submit(new CamelloCallable("Michi", meta));
        Future<String> camel4 = orquestador.submit(new CamelloCallable("Mew", meta));

        List<String> cronolog = List.of(
            camel1.get(),
            camel2.get(),
            camel3.get(),
            camel4.get()
        );

        cronolog.forEach(System.out::println);

        orquestador.awaitTermination(7, TimeUnit.SECONDS);
    }
}
