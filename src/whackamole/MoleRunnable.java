package whackamole;

import java.util.Random;

public class MoleRunnable implements Runnable {

    private final int intervallo;
    private final Random random = new Random();
    private int buca;

    public MoleRunnable(int intervallo) {
        this.intervallo = intervallo;
    }

    public int getBuca() {
        return buca;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            buca = random.nextInt(9); // numero da 0 a 8
            System.out.println("Talpa in buca: " + buca);

            try {
                Thread.sleep(intervallo);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
