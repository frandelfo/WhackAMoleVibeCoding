package whackamole;

public class GestoreGioco implements Runnable {

    private final int intervallo;

    public GestoreGioco(int intervallo) {
        this.intervallo = intervallo;
    }

    @Override
    public void run() {
        MoleRunnable mole = new MoleRunnable(intervallo);
        Thread moleThread = new Thread(mole);
        moleThread.start();

        while (!Thread.currentThread().isInterrupted()) {
            int buca = mole.getBuca();
            System.out.println("GestoreGioco - buca attiva: " + buca);

            try {
                Thread.sleep(intervallo);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        moleThread.interrupt();
    }
}
