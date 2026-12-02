package es.ejercicio1;

import java.util.concurrent.*;

/**
 * @author manana
 **/
public class TorneoSchedule {

    public static void comenzarCarrera(int delay, int intervalo) throws InterruptedException, ExecutionException {

        /*
            Permite programar tareas que para que se ejecuten despues de un tiempo determinado
            o de forma periodica.

            1. schedule() = ejecuta una tarea despues de un retraso
         */

        Meta meta = new Meta();
        ScheduledExecutorService orchestrator = Executors.newScheduledThreadPool(6);

        System.out.println("Preparados para comenzar la carrera");

        ScheduledFuture<?> emisionDiferida = orchestrator.scheduleAtFixedRate(
                () -> System.out.println("Manolo Lama: La carrera continua!!!!"),
                delay,
                intervalo,
                TimeUnit.MILLISECONDS);

        Future<?> camel1 = orchestrator.submit(new CamelloRunnable("Viento", meta));
        Future<?> camel2 = orchestrator.submit(new CamelloRunnable("ISAAC", meta));
        Future<?> camel3 = orchestrator.submit(new CamelloRunnable("Arumeldyr", meta));
        Future<?> camel4 = orchestrator.submit(new CamelloRunnable("Patata", meta));
        Future<?> camel5 = orchestrator.submit(new CamelloRunnable("Destello", meta));

        camel1.get();
        camel2.get();
        camel3.get();
        camel4.get();
        camel5.get();


        emisionDiferida.cancel(false);
        orchestrator.shutdown();
    }

    public static void comenzarCarrera(int delay, int intervalo, int threads) throws InterruptedException, ExecutionException {

        /*
            Permite programar tareas que para que se ejecuten despues de un tiempo determinado
            o de forma periodica.

            2. scheduleAtFixedRate() = ejecuta una tarea despues de un retraso y
            la repite con un intervalo de tiempo
         */

        Meta meta = new Meta();
        ScheduledExecutorService orchestrator = Executors.newScheduledThreadPool(threads);

        System.out.println("Preparados para comenzar la carrera");

        ScheduledFuture<?> emisionDiferida = orchestrator.scheduleWithFixedDelay(
                () -> System.out.println("Manolo Lama: La carrera continua!!!!"),
                delay,
                intervalo,
                TimeUnit.MILLISECONDS);

        Future<?> camel1 = orchestrator.submit(new CamelloRunnable("Viento", meta));
        Future<?> camel2 = orchestrator.submit(new CamelloRunnable("ISAAC", meta));
        Future<?> camel3 = orchestrator.submit(new CamelloRunnable("Arumeldyr", meta));
        Future<?> camel4 = orchestrator.submit(new CamelloRunnable("Patata", meta));
        Future<?> camel5 = orchestrator.submit(new CamelloRunnable("Destello", meta));

        camel1.get();
        camel2.get();
        camel3.get();
        camel4.get();
        camel5.get();


        emisionDiferida.cancel(false);
        orchestrator.shutdown();
    }
}
