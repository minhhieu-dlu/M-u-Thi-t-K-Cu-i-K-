package com.hieu.designpattern.strategy;

import java.util.ArrayList;
import java.util.List;

/**
 * Lớp Context (đã được nâng cấp)
 * Lớp này chứa một danh sách các mặt hàng và một tham chiếu đến một đối tượng Strategy.
 * Nó không biết về logic cụ thể của chiến lược. Nó chỉ làm việc với đối tượng Strategy
 * thông qua giao diện (interface) của Strategy.
 * Điều này cho phép Context có thể thay đổi chiến lược một cách linh hoạt lúc chạy (runtime).
 */
public class ShoppingCart {
    private List<Item> items;
    private PaymentStrategy paymentStrategy;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    /**
     * Thêm một mặt hàng vào giỏ.
     * @param item Mặt hàng cần thêm.
     */
    public void addItem(Item item) {
        this.items.add(item);
        System.out.println("Đã thêm '" + item.getName() + "' vào giỏ hàng.");
    }

    /**
     * Tính tổng số tiền của các mặt hàng trong giỏ.
     * @return Tổng số tiền.
     */
    public int calculateTotal() {
        int sum = 0;
        for (Item item : items) {
            sum += item.getPrice();
        }
        return sum;
    }

    /**
     * Hiển thị các mặt hàng trong giỏ.
     */
    public void displayCart() {
        System.out.println("\n--- Các mặt hàng trong giỏ của bạn ---");
        if (items.isEmpty()) {
            System.out.println("Giỏ hàng trống.");
        } else {
            for (Item item : items) {
                System.out.println("- " + item);
            }
        }
        System.out.println("------------------------------------");
    }

    /**
     * Phương thức để thiết lập chiến lược thanh toán.
     * Client (người dùng) sẽ gọi phương thức này để chọn phương thức thanh toán mong muốn.
     * @param paymentStrategy Chiến lược thanh toán được chọn.
     */
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    /**
     * Phương thức thực hiện thanh toán.
     * Lớp Context sẽ ủy quyền (delegate) hành vi thanh toán cho đối tượng Strategy mà nó đang giữ.
     */
    public void checkout() {
        int totalAmount = calculateTotal();
        if (totalAmount == 0) {
            System.out.println("Giỏ hàng của bạn đang trống, không thể thanh toán.");
            return;
        }

        // Kiểm tra xem đã có chiến lược nào được chọn chưa
        if (paymentStrategy == null) {
            System.out.println("Vui lòng chọn phương thức thanh toán.");
            return;
        }

        System.out.println("\nTổng số tiền cần thanh toán là: " + totalAmount + " VND");
        System.out.println("Đang tiến hành thanh toán...");

        // Gọi phương thức pay() của chiến lược đã được chọn
        paymentStrategy.pay(totalAmount);
    }
}
