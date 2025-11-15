package park.factory;

import park.attractions.*;

public class ObjectFactory {

    public static Attraction createAttraction(String type, String name, int capacity) {
        switch (type.toLowerCase()) {
            case "coaster": return new RollerCoaster(name, capacity);
            case "wheel": return new FerrisWheel(name, capacity);
            case "house": return new HauntedHouse(name, capacity);
            default: return null;
        }
    }
}
