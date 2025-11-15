package park;

import park.factory.ObjectFactory;
import park.storage.DataStorage;
import park.app.ParkSimulation;
import park.attractions.Attraction;

public class Main {
    public static void main(String[] args) {

        Attraction a1 = ObjectFactory.createAttraction("coaster", "Dragon Fury", 24);
        Attraction a2 = ObjectFactory.createAttraction("wheel", "Sky Eye", 30);
        Attraction a3 = ObjectFactory.createAttraction("house", "Night Horror", 15);

        DataStorage.add(a1);
        DataStorage.add(a2);
        DataStorage.add(a3);

        for (Attraction a : DataStorage.attractions) {
            if (a != null)
                ParkSimulation.runAttraction(a);
        }
    }
}
