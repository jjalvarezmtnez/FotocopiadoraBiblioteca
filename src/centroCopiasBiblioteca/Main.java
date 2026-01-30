package centroCopiasBiblioteca;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        CentroCopias centro = new CentroCopias();
        List<Estudiante> estudiantes = new ArrayList<>();
        List<Thread> hilos = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            Estudiante e = new Estudiante(i, centro);
            Thread t = new Thread(e);
            estudiantes.add(e);
            hilos.add(t);
            t.start();
        }

        Thread.sleep(20000);

        System.out.println("\n*** EL CENTRO DE COPIAS CIERRA ***\n");
        centro.cerrarCentro();

        for (Thread t : hilos) {
            t.join();
        }

        System.out.println("\n--- RESULTADOS FINALES ---");
        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println("Estudiante " + i + " hizo copias " +
                    estudiantes.get(i).getCopiasHechas() + " veces");
        }
    }
}
