package builder;

public class Client {
    public static void main(String[] args) {
        Director director = new Director();
        CarBuilder builder = new CarBuilder();

        System.out.println("===================================================");
        System.out.println(" Creando Carro Barato");
        System.out.println("===================================================");
        director.constructCheapCar(builder);
        Car cheapCar = builder.getCar();
        cheapCar.getCarSpecs();
        System.out.println("===================================================");

        System.out.println("===================================================");
        System.out.println(" Creando Carro Simple");
        System.out.println("===================================================");
        director.constructSimpleCarWithAll(builder);
        Car simpleCar = builder.getCar();
        simpleCar.getCarSpecs();
        System.out.println("===================================================");
    }
}
