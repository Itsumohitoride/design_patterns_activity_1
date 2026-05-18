package builder;

import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Car {
    private String motor;
    private String color;
    private String tires;
    private String soundSystem;
    private String interiors;
    private String sunroof;
    private String gps;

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
