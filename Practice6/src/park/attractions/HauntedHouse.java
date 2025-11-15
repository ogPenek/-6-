package park.attractions;

public class HauntedHouse extends Attraction {

    public HauntedHouse(String name, int capacity) {
        super(name, capacity);
    }

    @Override
    public void start() {
        System.out.println("HauntedHouse " + name + " starts.");
    }

    @Override
    public void stop() {
        System.out.println("HauntedHouse " + name + " stops.");
    }

    @Override
    public void performMaintenance() {
        System.out.println("HauntedHouse " + name + " maintenance.");
    }
}
