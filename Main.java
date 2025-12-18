package smarttraffic;

import smarttraffic.controller.TrafficController;

public class Main {
    public static void main(String[] args) {
        try {
            TrafficController controller = new TrafficController();
            controller.controlTraffic();
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
        }
    }
}
