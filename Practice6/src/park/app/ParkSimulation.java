package park.app;

import park.attractions.Attraction;

public class ParkSimulation {

    public static void runAttraction(Attraction attraction) {
        attraction.start();
        attraction.performMaintenance();
        attraction.stop();
    }
}
