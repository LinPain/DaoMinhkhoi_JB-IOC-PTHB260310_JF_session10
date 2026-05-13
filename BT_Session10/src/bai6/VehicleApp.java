package bai6;

import java.util.ArrayList;
import java.util.Scanner;

public class VehicleApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Vehicle> list = new ArrayList<>();

        // Dữ liệu mẫu ban đầu
        list.add(new Car("Toyota", 2022, "Xăng"));
        list.add(new Motorcycle("Yamaha", 2023, "Xăng"));
        list.add(new Truck("Volvo", 2020, "Dầu"));

        int choice;
        do {
            System.out.println("\n========== VEHICLE MANAGEMENT MENU ==========");
            System.out.println("1. Hiển thị thông tin tất cả phương tiện");
            System.out.println("2. Kiểm tra Overriding: startEngine()");
            System.out.println("3. Kiểm tra Overloading: move()");
            System.out.println("4. Kiểm tra đa hình runtime (mảng Vehicle[])");
            System.out.println("5. Gọi các hành vi đặc trưng theo loại");
            System.out.println("6. Thêm phương tiện mới (Car/Motorcycle/Truck)");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();
            sc.nextLine(); // Đọc bỏ dòng trống

            switch (choice) {
                case 1:
                    for (Vehicle v : list) v.showInfo();
                    break;
                case 2:
                    for (Vehicle v : list) v.startEngine();
                    break;
                case 3:
                    if (!list.isEmpty()) {
                        list.get(0).move();
                        list.get(0).move(80);
                    }
                    break;
                case 4:
                    System.out.println("--- Đa hình thực thi thông qua danh sách Vehicle ---");
                    for (Vehicle v : list) {
                        System.out.print(v.getClass().getSimpleName() + " -> ");
                        v.startEngine();
                    }
                    break;
                case 5:
                    for (Vehicle v : list) {
                        if (v instanceof Car) ((Car) v).openTrunk();
                        else if (v instanceof Motorcycle) ((Motorcycle) v).doWheelie();
                        else if (v instanceof Truck) ((Truck) v).loadCargo();
                    }
                    break;
                case 6:
                    System.out.print("Chọn loại (1-Car, 2-Moto, 3-Truck): ");
                    int type = sc.nextInt(); sc.nextLine();
                    System.out.print("Nhập hãng: "); String b = sc.nextLine();
                    System.out.print("Nhập năm: "); int y = sc.nextInt(); sc.nextLine();
                    System.out.print("Loại nhiên liệu: "); String f = sc.nextLine();

                    if (type == 1) list.add(new Car(b, y, f));
                    else if (type == 2) list.add(new Motorcycle(b, y, f));
                    else if (type == 3) list.add(new Truck(b, y, f));
                    break;
                case 0:
                    System.out.println("Kết thúc chương trình!");
                    break;
            }
        } while (choice != 0);
    }
}
