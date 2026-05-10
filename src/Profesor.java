public class Profesor extends Thread {

    private final Deposito deposito;
    private final String nombre;

    public Profesor(String nombre, Deposito deposito) {
        this.nombre = nombre;
        this.deposito = deposito;
    }

    @Override
    public void run() {

        try {
            while (true) {

                Thread.sleep((int)(Math.random() * 1500));

                String cafe = deposito.consumirCafe(nombre);

                if (cafe == null) break;

                Thread.sleep((int)(Math.random() * 2000));
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Profesor " + nombre + " termina.");
    }
}