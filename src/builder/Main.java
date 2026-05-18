package builder;

public class Main {
    public static void main(String[] args) {
        Director director = new Director();
        CarBuilder builder = new CarBuilder();

        System.out.println("===================================================");
        System.out.println(" Creando Carro Barato");
        System.out.println("===================================================");
        director.contructorCheapCar(builder);
        Car cheapCar = builder.getCar();
        cheapCar.getCarSpecs();
        System.out.println("===================================================");

        System.out.println("===================================================");
        System.out.println(" Creando Carro Simple");
        System.out.println("===================================================");
        director.contructorSimpleCarWithAll(builder);
        Car simpleCar = builder.getCar();
        simpleCar.getCarSpecs();
        System.out.println("===================================================");
    }
}
