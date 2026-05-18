package builder;

public class CarBuilder implements Builder{
    private String motor = "";
    private String color = "";
    private String tires = "";
    private String soundSystem = "";
    private String interiors = "";
    private String sunroof = "";
    private String gps = "";

    @Override
    public Builder setMotor(String motor) {
        this.motor = motor;
        return this;
    }

    @Override
    public Builder setColor(String color) {
        this.color = color;
        return this;
    }

    @Override
    public Builder setTires(String tires) {
        this.tires = tires;
        return this;
    }

    @Override
    public Builder setSoundSystem(String soundSystem) {
        this.soundSystem = soundSystem;
        return this;
    }

    @Override
    public Builder setInteriors(String interiors) {
        this.interiors = interiors;
        return this;
    }

    @Override
    public Builder setSunroof(String sunroof) {
        this.sunroof = sunroof;
        return this;
    }

    @Override
    public Builder setGps(String gps) {
        this.gps = gps;
        return null;
    }

    public Car getCar() {
        return new Car(motor, color, tires, soundSystem, interiors, sunroof, gps);
    }
}
