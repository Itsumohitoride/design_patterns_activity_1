package builder;

public class Director {
    public void constructSimpleCarWithAll(Builder builder) {
        builder.setMotor("Simple motor")
                .setColor("Simple color")
                .setTires("Simple tires")
                .setSoundSystem("Simple sound system")
                .setInteriors("Simple interiors")
                .setSunroof("Simple sunroof")
                .setGps("Simple GPS");
    }

    public void constructCheapCar(Builder builder) {
        builder.setMotor("Cheap motor")
                .setColor("Cheap color")
                .setTires("Cheap tires")
                .setSoundSystem("Cheap sound system")
                .setInteriors("Cheap interiors");
    }
}
