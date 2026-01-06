package controller;

import model.*;
import sensors.TrafficSensor;
import utils.FileLogger;

public class TrafficController {

    private TrafficSignal[] signals;
    private TrafficSensor[] sensors;

    public TrafficController() {
        signals = new TrafficSignal[] {
                new TrafficSignal("North"),
                new TrafficSignal("South"),
                new TrafficSignal("East"),
                new TrafficSignal("West")
        };

        sensors = new TrafficSensor[] {
                new TrafficSensor(),
                new TrafficSensor(),
                new TrafficSensor(),
                new TrafficSensor()
        };

        for (TrafficSensor s : sensors) s.start();
    }

    public void updateSignals() {
        int maxDensity = -1;
        int priorityIndex = 0;

        // find highest traffic direction
        for (int i = 0; i < signals.length; i++) {
            int d = sensors[i].calculateDensity();

            if (d > maxDensity) {
                maxDensity = d;
                priorityIndex = i;
            }
        }

        // update all to RED
        for (TrafficSignal s : signals) {
            s.setLight(SignalLight.RED);
        }

        // give GREEN to highest density
        signals[priorityIndex].setLight(SignalLight.GREEN);

        // print state
        System.out.println("\n--- Traffic Update ---");
        for (TrafficSignal s : signals)
            System.out.println(s);

        // log into file
        String logMessage = "Priority: " + signals[priorityIndex].getDirection() +
                " | Density: " + maxDensity;
        FileLogger.log(logMessage);
    }

    public TrafficSignal[] getSignals() {
        return signals;
    }
}
