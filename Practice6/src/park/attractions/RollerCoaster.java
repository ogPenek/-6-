package park.attractions;

public class RollerCoaster extends Attraction {

    public RollerCoaster(String name, int capacity) {
        super(name, capacity);
    }

    @Override
    public void start() {
        System.out.println("RollerCoaster " + name + " starts.");
    }

    @Override
    public void stop() {
        System.out.println("RollerCoaster " + name + " stops.");
    }

    @Override
    public void performMaintenance() {
        System.out.println("RollerCoaster " + name + " maintenance.");
    }
}
