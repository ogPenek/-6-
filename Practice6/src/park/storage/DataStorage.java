package park.storage;

import park.attractions.Attraction;

public class DataStorage {
    public static Attraction[] attractions = new Attraction[10];
    public static int index = 0;

    public static void add(Attraction a) {
        attractions[index++] = a;
    }
}
