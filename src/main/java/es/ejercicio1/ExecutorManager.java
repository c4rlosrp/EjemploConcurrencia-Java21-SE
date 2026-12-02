package es.ejercicio1;

import java.util.concurrent.ExecutorService;

public class ExecutorManager {

    public static void executor(ExecutorService orchestrator, Meta meta){
        orchestrator.execute(new CamelloRunnable("Luna", meta));
        orchestrator.execute(new CamelloRunnable("Sol", meta));
        orchestrator.execute(new CamelloRunnable("Atreyu", meta));
        orchestrator.execute(new CamelloRunnable("FollowMe", meta));
        orchestrator.execute(new CamelloRunnable("Turbo", meta));
        orchestrator.execute(new CamelloRunnable("TDI", meta));
        orchestrator.execute(new CamelloRunnable("aGases", meta));
        orchestrator.execute(new CamelloRunnable("Estirao", meta));
        orchestrator.execute(new CamelloRunnable("Potentis", meta));
        orchestrator.execute(new CamelloRunnable("Artax", meta));
        orchestrator.execute(new CamelloRunnable("Furia", meta));
        orchestrator.execute(new CamelloRunnable("Jarrines", meta));
        orchestrator.execute(new CamelloRunnable("teLLevo", meta));
        orchestrator.execute(new CamelloRunnable("deFogueo", meta));
        orchestrator.execute(new CamelloRunnable("Fusilen", meta));
    }

}
