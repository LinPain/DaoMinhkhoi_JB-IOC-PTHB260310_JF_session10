package bai6;

class Motorcycle extends MotorVehicle {
    public Motorcycle(String brand, int year, String fuelType) {
        super(brand, year, fuelType);
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle [" + brand + "]: Vroom Vroom! High pitch roar.");
    }

    public void doWheelie() {
        System.out.println(brand + " is doing a wheelie! Look at that balance!");
    }
}
