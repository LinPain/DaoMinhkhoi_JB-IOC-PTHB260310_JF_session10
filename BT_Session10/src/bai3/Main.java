package bai3;

public class Main {
    public static void main(String[] args) {
        Computer myComputer = new Computer();

        double base = 1000.0;
        double tax = 100.0;
        double discount = 50.0;

        // Gọi phiên bản 1
        double p1 = myComputer.calculatePrice(base);
        System.out.printf("Kết quả: %.2f\n\n", p1);

        // Gọi phiên bản 2
        double p2 = myComputer.calculatePrice(base, tax);
        System.out.printf("Kết quả: %.2f\n\n", p2);

        // Gọi phiên bản 3
        double p3 = myComputer.calculatePrice(base, tax, discount);
        System.out.printf("Kết quả: %.2f\n\n", p3);
    }
}
