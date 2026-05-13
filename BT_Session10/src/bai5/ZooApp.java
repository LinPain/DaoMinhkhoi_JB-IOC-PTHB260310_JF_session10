package bai5;

import java.util.Scanner;

public class ZooApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Tạo danh sách động vật để kiểm tra đa hình
        Animal[] zoo = {
                new Dog("Buddy", 3, true),
                new Cat("Kitty", 2, true),
                new Elephant("Jumbo", 10, false)
        };

        int choice;
        do {
            System.out.println("\n========== ZOO MANAGEMENT MENU ==========");
            System.out.println("1. Tạo đối tượng và hiển thị thông tin (Kế thừa + super)");
            System.out.println("2. Kiểm tra Overriding: gọi makeSound() từng con vật");
            System.out.println("3. Kiểm tra Overloading: gọi eat() và eat(String)");
            System.out.println("4. Kiểm tra đa hình runtime (Animal array)");
            System.out.println("5. Gọi phương thức đặc trưng của từng loài");
            System.out.println("0. Thoát chương trình");
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("--- Thông tin các con vật ---");
                    for (Animal a : zoo) a.showInfo();
                    break;
                case 2:
                    System.out.println("--- Tiếng kêu các loài (Overriding) ---");
                    for (Animal a : zoo) a.makeSound();
                    break;
                case 3:
                    System.out.println("--- Thói quen ăn uống (Overloading) ---");
                    zoo[0].eat();
                    zoo[0].eat("Bone");
                    break;
                case 4:
                    System.out.println("--- Đa hình Runtime ---");
                    for (Animal a : zoo) {
                        System.out.print("Đối tượng kiểu " + a.getClass().getSimpleName() + ": ");
                        a.makeSound();
                    }
                    break;
                case 5:
                    System.out.println("--- Hành động đặc trưng (Downcasting) ---");
                    for (Animal a : zoo) {
                        if (a instanceof Dog) ((Dog) a).fetchBall();
                        else if (a instanceof Cat) ((Cat) a).climbTree();
                        else if (a instanceof Elephant) ((Elephant) a).sprayWater();
                    }
                    break;
                case 0:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
        sc.close();
    }
}
