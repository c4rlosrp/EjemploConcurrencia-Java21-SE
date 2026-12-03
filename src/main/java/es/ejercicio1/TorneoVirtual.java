package es.ejercicio1;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author manana
 **/
public class TorneoVirtual {

    public static void comenzarTorneo() throws InterruptedException, ExecutionException {

        /*
         *  En lugar de utilizar de la plataforma, creera un hilo virtual por tarea
         */
        Meta meta = new Meta();
        ExecutorService orquestador = Executors.newVirtualThreadPerTaskExecutor();
        ExecutorService exec = Executors.newCachedThreadPool();

        List<Callable<String>> caravanaVirtual = new ArrayList<>();
        List<Callable<String>> caravanaReal = new ArrayList<>();

        for (int i = 0; i <= 50; i++) {
            if (i%2==0)
                caravanaVirtual.add(new CamelloCallable(NombresCamellos.NOMBRES.get(i), meta));
            else
                caravanaReal.add(new CamelloCallable(NombresCamellos.NOMBRES.get(i), meta));
        }

        exec.invokeAll(caravanaReal);
        orquestador.invokeAll(caravanaVirtual);


        if(orquestador.isTerminated() && exec.isTerminated() ) {
            orquestador.shutdown();
            exec.shutdown();
        }
//        Thread.sleep(5000);
//        List<Runnable> pendientes = orquestador.shutdownNow();
//        pendientes.forEach(r -> orquestador.execute(r));

    }
}
