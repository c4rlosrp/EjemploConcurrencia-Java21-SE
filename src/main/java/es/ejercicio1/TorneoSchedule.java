package es.ejercicio1;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * @author manana
 **/
public class TorneoSchedule {

    public static void comenzarCarrera() throws InterruptedException{

        /*
            Permite programar tareas que para que se ejecuten despues de un tiempo determinado
            o de forma periodica.

            1. schedule() = ejecuta una tarea despues de un retraso
         */

        Meta meta = new Meta();
        ScheduledExecutorService orchestrator = Executors.newScheduledThreadPool(5);

        System.out.println("Preparados para comenzar la carrera");

        orchestrator.schedule(new CamelloRunnable("Viento", meta), 0, TimeUnit.SECONDS);
        orchestrator.schedule(new CamelloRunnable("ISAAC", meta), 2, TimeUnit.SECONDS);
        orchestrator.schedule(new CamelloRunnable("Arumeldyr", meta), 4, TimeUnit.SECONDS);
        orchestrator.schedule(new CamelloRunnable("Patata", meta), 6, TimeUnit.SECONDS);
        orchestrator.schedule(new CamelloRunnable("Destello", meta), 8, TimeUnit.SECONDS);

        orchestrator.shutdown();

    }
}
