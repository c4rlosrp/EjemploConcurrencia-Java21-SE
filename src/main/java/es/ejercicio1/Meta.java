package es.ejercicio1;

/**
 * @author manana
 **/
public class Meta {

    private int posicion = 0;
    public void llegarMeta(String nombre){


        synchronized (this) {
            int currentPosition = posicion;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            posicion = currentPosition + 1;
            System.out.println(nombre + " ha llegado a la posicion " + posicion);

            if (posicion == 1)
                System.err.println(nombre + " ha ganado la carrera!!!");

        }
    }
}
