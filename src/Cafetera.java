public class Cafetera extends Thread {

    private Deposito deposito;

    public Cafetera(Deposito deposito) {

        this.deposito = deposito;
    }

    @Override
    public void run() {

        int contador = 1;

        try {

            while (contador <= deposito.getMaxCafes()) {

                Thread.sleep(2000);

                deposito.producirCafe("Cafe " + contador);

                contador++;
            }

            deposito.finalizarProduccion();

        } catch (InterruptedException e) {

            e.printStackTrace();
        }
    }
}