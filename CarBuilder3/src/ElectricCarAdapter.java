public class ElectricCarAdapter implements Car {
    private final ElectricCar electricCar;

    public ElectricCarAdapter(ElectricCar electricCar) {
        this.electricCar = electricCar;
    }

    @Override
    public void refuel() {
        electricCar.charge();
    }

    @Override
    public void drive() {
        electricCar.move();
    }
}
