package park.attractions;

public abstract class Attraction {
    protected String name;
    protected int capacity;

    public Attraction(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public abstract void start();
    public abstract void stop();
    public abstract void performMaintenance();

    public String getName() {
        return name;
    }
}
