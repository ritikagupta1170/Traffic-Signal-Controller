package smarttraffic.sensors;

import java.util.Random;
import smarttraffic.controller.DensityCalculator;

public class TrafficSensor extends Thread implements DensityCalculator {

    private int density = 0;
    private boolean running = true;

    @Override
    public void run() {
        Random r = new Random();
        while (running) {
            density = r.nextInt(100); // random traffic density
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {}
        }
    }

    public int calculateDensity() {
        return density;
    }

    public void stopSensor() {
        running = false;
    }
}
