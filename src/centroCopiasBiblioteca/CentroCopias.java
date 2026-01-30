package centroCopiasBiblioteca;

public class CentroCopias {
    private boolean fotocopiadora1Libre = true;
    private boolean fotocopiadora2Libre = true;
    private boolean abierto = true;

    public synchronized int solicitarMaquina(int idEstudiante) throws InterruptedException {
        System.out.println("Estudiante " + idEstudiante + " solicita máquina.");

        while (abierto && !fotocopiadora1Libre && !fotocopiadora2Libre) {
            wait();
        }

        if (!abierto) return -1;

        if (fotocopiadora1Libre) {
            fotocopiadora1Libre = false;
            System.out.println("Estudiante " + idEstudiante + " usa máquina 1.");
            return 1;
        } else {
            fotocopiadora2Libre = false;
            System.out.println("Estudiante " + idEstudiante + " usa máquina 2.");
            return 2;
        }
    }

    public synchronized void liberarMaquina(int numMaquina, int idEstudiante) {

        if (numMaquina == 1) {
            fotocopiadora1Libre = true;
        } else if (numMaquina == 2) {
            fotocopiadora2Libre = true;
        }

        System.out.println("Estudiante " + idEstudiante + " termina y libera máquina " + numMaquina);
        notifyAll();
    }

    public synchronized void cerrarCentro() {
        abierto = false;
        notifyAll();
    }

    public synchronized boolean estaAbierto() {
        return abierto;
    }
}
