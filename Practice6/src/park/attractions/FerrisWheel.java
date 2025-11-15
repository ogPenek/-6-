package park.attractions;

public class FerrisWheel extends Attraction {

    public FerrisWheel(String name, int capacity) {
        super(name, capacity);
    }

    @Override
    public void start() {
        System.out.println("FerrisWheel " + name + " starts.");
    }

    @Override
    public void stop() {
        System.out.println("FerrisWheel " + name + " stops.");
    }

    @Override
    public void performMaintenance() {
        System.out.println("FerrisWheel " + name + " maintenance.");
    }
}
