import java.util.LinkedList;
import java.util.Queue;

public class Deposito {

    private Queue<String> cafes = new LinkedList<>();

    private int capacidadMaxima;
    private int totalProducidos = 0;
    private int maxCafes;

    private boolean terminado = false;

    public Deposito(int capacidadMaxima, int maxCafes) {

        this.capacidadMaxima = capacidadMaxima;
        this.maxCafes = maxCafes;
    }

    public synchronized void producirCafe(String cafe) throws InterruptedException {

        while (cafes.size() == capacidadMaxima) {

            System.out.println("Cafetera espera (depósito lleno)");

            wait();
        }

        cafes.add(cafe);

        totalProducidos++;

        System.out.println("Cafetera prepara y deposita " + cafe +
                ". En depósito: " + cafes.size());

        notifyAll();
    }

    public synchronized String consumirCafe(String profesor) throws InterruptedException {

        while (cafes.isEmpty()) {

            if (terminado) {
                return null;
            }

            System.out.println("Profesor " + profesor +
                    " espera (depósito vacío)");

            wait();
        }

        String cafe = cafes.poll();

        System.out.println("Profesor " + profesor +
                " retira " + cafe +
                ". En depósito: " + cafes.size());

        notifyAll();

        return cafe;
    }

    public synchronized void finalizarProduccion() {

        terminado = true;

        notifyAll();

        System.out.println("La cafetera ha terminado la producción.");
    }

    public int getMaxCafes() {
        return maxCafes;
    }
}