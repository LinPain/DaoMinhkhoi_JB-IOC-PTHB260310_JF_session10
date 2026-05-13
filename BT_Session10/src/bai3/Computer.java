package bai3;

class Computer {

    // Phiên bản 1: Chỉ tính theo giá gốc
    public double calculatePrice(double basePrice) {
        System.out.println("--- Đang sử dụng công thức: Giá gốc ---");
        return basePrice;
    }

    // Phiên bản 2: Tính theo giá gốc + thuế (VAT)
    public double calculatePrice(double basePrice, double tax) {
        System.out.println("--- Đang sử dụng công thức: Giá gốc + Thuế ---");
        return basePrice + tax;
    }

    // Phiên bản 3: Tính theo giá gốc + thuế - giảm giá (discount)
    public double calculatePrice(double basePrice, double tax, double discount) {
        System.out.println("--- Đang sử dụng công thức: Giá gốc + Thuế - Giảm giá ---");
        return basePrice + tax - discount;
    }
}
