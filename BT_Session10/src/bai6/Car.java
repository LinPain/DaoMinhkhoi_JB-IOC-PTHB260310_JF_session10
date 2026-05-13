package bai6;

class Car extends MotorVehicle {
    public Car(String brand, int year, String fuelType) {
        super(brand, year, fuelType);
    }

    @Override
    public void startEngine() {
        System.out.println("Car [" + brand + "]: Engine purrs smoothly.");
    }

    public void openTrunk() {
        System.out.println(brand + " trunk is now open.");
    }
}