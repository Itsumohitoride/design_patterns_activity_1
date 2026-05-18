package builder;

public class Car {
    private final String motor;
    private final String color;
    private final String tires;
    private final String soundSystem;
    private final String interiors;
    private final String sunroof;
    private final String gps;

    public Car(String motor, String color, String tires, String soundSystem, String interiors, String sunroof, String gps){
        this.motor = motor;
        this.color = color;
        this.tires = tires;
        this.soundSystem = soundSystem;
        this.interiors = interiors;
        this.sunroof = sunroof;
        this.gps = gps;
    }

    public void getCarSpecs() {
        System.out.println("motor: " + motor);
        System.out.println("color: " + color);
        System.out.println("tires: " + tires);
        System.out.println("soundSystem: " + soundSystem);
        System.out.println("interiors: " + interiors);
        System.out.println("sunroof: " + sunroof);
        System.out.println("gps: " + gps);
    }
}
