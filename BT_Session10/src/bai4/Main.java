package bai4;

public class Main {
    public static void main(String[] args) {
        // Tạo object Car
        Car myCar = new Car();
        myCar.printStatus();

        // Gọi phiên bản không tham số
        myCar.accelerate();
        myCar.printStatus();

        // Gọi phiên bản 1 tham số
        myCar.accelerate(25);
        myCar.printStatus();

        // Gọi phiên bản 2 tham số
        myCar.accelerate(5, 4); // 5 * 4 = 20 km/h
        myCar.printStatus();
    }
}
