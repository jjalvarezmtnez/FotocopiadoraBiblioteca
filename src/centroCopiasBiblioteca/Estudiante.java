package centroCopiasBiblioteca;

import java.util.Random;

public class Estudiante implements Runnable {

    private int id;
    private CentroCopias centro;
    private int copiasHechas = 0;
    private Random random = new Random();

    public Estudiante(int id, CentroCopias centro) {
        this.id = id;
        this.centro = centro;
    }

    public int getCopiasHechas() {
        return copiasHechas;
    }

    @Override
    public void run() {
        try {
            while (centro.estaAbierto()) {

                System.out.println("Estudiante " + id + " está estudiando");
                Thread.sleep(random.nextInt(2000) + 500);

                int maquina = centro.solicitarMaquina(id);

                if (maquina == -1) break;

                Thread.sleep(random.nextInt(1500) + 500);
                copiasHechas++;

                centro.liberarMaquina(maquina, id);
            }

            System.out.println("Estudiante " + id + " termina su jornada");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
