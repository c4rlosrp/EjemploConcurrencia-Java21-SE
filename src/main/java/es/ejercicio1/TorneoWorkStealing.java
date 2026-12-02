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

    public static void comenzarTorneo(int n) throws InterruptedException, ExecutionException {

        /*
         *  Esta variante hace que los workers (trabajadores) redistribuyan las tareas pendientes
         *  en hilos disponibles para reducir los tiempos de inactividad.
         *  ForkJoinPool
         */

        Meta meta = new Meta();
        ExecutorService orquestador = Executors.newWorkStealingPool(n);
        List<Callable<String>> caravana = List.of(
            new CamelloCallable("Chincheta", meta),
            new CamelloCallable("Panceta", meta),
            new CamelloCallable("Michi", meta),
            new CamelloCallable("Mew", meta)
        );
        List<Future<String>> cronolog = orquestador.invokeAll(caravana);

        cronolog.forEach(f -> {
            if (f.isDone()) {
                try {
                    System.out.println(f.get());
                } catch (InterruptedException | ExecutionException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        orquestador.awaitTermination(7, TimeUnit.SECONDS);
    }
}
