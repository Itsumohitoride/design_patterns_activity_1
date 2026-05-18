package builder;

public interface Builder {
    Builder setMotor(String motor);
    Builder setColor(String color);
    Builder setTires(String tires);
    Builder setSoundSystem(String soundSystem);
    Builder setInteriors(String interiors);
    Builder setSunroof(String sunroof);
    Builder setGps(String gps);
}
