public class Main {

    public static void main(String[] args) {

        Deposito deposito = new Deposito(5, 20);

        Cafetera cafetera = new Cafetera(deposito);

        Profesor p1 = new Profesor("Ana", deposito);
        Profesor p2 = new Profesor("Luis", deposito);
        Profesor p3 = new Profesor("Marta", deposito);

        cafetera.start();
        p1.start();
        p2.start();
        p3.start();

        try {
            cafetera.join();
            p1.join();
            p2.join();
            p3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Programa finalizado correctamente.");
    }
}