package es.ejercicio1;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Meta {

    private int posicion = 0;
    private Lock gate = new ReentrantLock();

    public int llegarMeta(String nombre) {
        //synchronized (this) {
        gate.lock();
            int currentPosicion = posicion;
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return -1;
        }
        posicion = currentPosicion + 1;

        gate.unlock();

        System.out.println(nombre + " ha llegado en la posicion " + posicion);

            if (posicion == 1) {
                System.err.println("Ha ganado " + nombre);
            }
       // }
        return posicion;
    }

}
