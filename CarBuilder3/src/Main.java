public class Main {
    public static void testDrive(Car car) {
        car.refuel();
        car.drive();
    }

    public static void main(String[] args) {
        System.out.println("Using Electric Car through Adapter");

        ElectricCar tesla = new ElectricCar();
        Car adaptedTesla = new ElectricCarAdapter(tesla);

        testDrive(adaptedTesla);
    }
}
