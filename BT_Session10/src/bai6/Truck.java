package bai6;

class Truck extends MotorVehicle {
    public Truck(String brand, int year, String fuelType) {
        super(brand, year, fuelType);
    }

    @Override
    public void startEngine() {
        System.out.println("Truck [" + brand + "]: Heavy diesel engine rumbling.");
    }

    public void loadCargo() {
        System.out.println(brand + " is loading heavy cargo into the back.");
    }
}
