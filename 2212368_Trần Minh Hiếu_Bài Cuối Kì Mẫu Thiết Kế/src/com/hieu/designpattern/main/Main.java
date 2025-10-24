package com.hieu.designpattern.main;

import com.hieu.designpattern.strategy.CreditCardPayment;
import com.hieu.designpattern.strategy.Item;
import com.hieu.designpattern.strategy.MoMoPayment;
import com.hieu.designpattern.strategy.PaypalPayment;
import com.hieu.designpattern.strategy.ShoppingCart;
import com.hieu.designpattern.strategy.PaymentStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Lớp Client (Phiên bản cuối cùng - Tương tác cao)
 * Mô phỏng một ứng dụng console mua sắm hoàn chỉnh, cho phép người dùng
 * tự chọn sản phẩm và phương thức thanh toán.
 */
public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static List<Item> availableItems = new ArrayList<>();
    private static ShoppingCart cart = new ShoppingCart();

    public static void main(String[] args) {
        // 1. Khởi tạo các sản phẩm có trong cửa hàng
        setupStore();

        // 2. Bắt đầu vòng lặp mua sắm
        runShoppingLoop();

        // 3. Nếu giỏ hàng có đồ, tiến hành thanh toán
        if (cart.calculateTotal() > 0) {
            selectPaymentMethod();
            cart.checkout();
        }

        System.out.println("\nCảm ơn bạn đã mua sắm tại HieuTech! Hẹn gặp lại!");
        scanner.close();
    }

    /**
     * Khởi tạo danh sách các mặt hàng của cửa hàng.
     */
    private static void setupStore() {
        System.out.println("Chào mừng bạn đến với cửa hàng công nghệ HieuTech!");
        System.out.println("===================================================");
        availableItems.add(new Item("Laptop Gaming ROG", 35000000));
        availableItems.add(new Item("Chuột không dây Logitech", 850000));
        availableItems.add(new Item("Bàn phím cơ Filco", 3200000));
        availableItems.add(new Item("Màn hình Dell UltraSharp 27\"", 12500000));
        availableItems.add(new Item("Tai nghe Sony WH-1000XM5", 8990000));
    }

    /**
     * Vòng lặp chính cho phép người dùng tương tác với cửa hàng.
     */
    private static void runShoppingLoop() {
        String choice;
        while (true) {
            printMainMenu();
            choice = scanner.nextLine();

            if ("1".equals(choice)) {
                displayAvailableItems();
            } else if ("2".equals(choice)) {
                addItemToCart();
            } else if ("3".equals(choice)) {
                cart.displayCart();
                System.out.println("=> TỔNG CỘNG: " + cart.calculateTotal() + " VND");
            } else if ("4".equals(choice)) {
                System.out.println("Tiến hành thanh toán...");
                break; // Thoát vòng lặp để thanh toán
            } else {
                System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại.");
            }
        }
    }

    /**
     * In ra menu chính của ứng dụng.
     */
    private static void printMainMenu() {
        System.out.println("\n--- MENU CHÍNH ---");
        System.out.println("1. Xem danh sách sản phẩm");
        System.out.println("2. Thêm sản phẩm vào giỏ hàng");
        System.out.println("3. Xem giỏ hàng");
        System.out.println("4. Thanh toán và thoát");
        System.out.print("Lựa chọn của bạn: ");
    }

    /**
     * Hiển thị các sản phẩm đang có bán.
     */
    private static void displayAvailableItems() {
        System.out.println("\n--- DANH SÁCH SẢN PHẨM ---");
        for (int i = 0; i < availableItems.size(); i++) {
            System.out.println((i + 1) + ". " + availableItems.get(i));
        }
    }

    /**
     * Logic để người dùng chọn và thêm sản phẩm vào giỏ.
     */
    private static void addItemToCart() {
        displayAvailableItems();
        System.out.print("Nhập số thứ tự sản phẩm muốn thêm vào giỏ: ");
        try {
            int itemIndex = Integer.parseInt(scanner.nextLine()) - 1;
            if (itemIndex >= 0 && itemIndex < availableItems.size()) {
                Item selectedItem = availableItems.get(itemIndex);
                cart.addItem(selectedItem);
            } else {
                System.out.println("Số thứ tự không hợp lệ.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Vui lòng nhập một con số.");
        }
    }

    /**
     * Logic để người dùng chọn phương thức thanh toán.
     */
    private static void selectPaymentMethod() {
        while (true) {
            System.out.println("\n--- CHỌN PHƯƠNG THỨC THANH TOÁN ---");
            System.out.println("1. Thẻ Tín Dụng");
            System.out.println("2. PayPal");
            System.out.println("3. Ví MoMo");
            System.out.print("Lựa chọn của bạn (1, 2 hoặc 3): ");

            String choice = scanner.nextLine();
            PaymentStrategy strategy = null;

            if ("1".equals(choice)) {
                System.out.println("Bạn đã chọn thanh toán bằng Thẻ Tín Dụng.");
                strategy = new CreditCardPayment("TRAN MINH HIEU", "1234-5678-9012-3456", "123", "12/28");
            } else if ("2".equals(choice)) {
                System.out.println("Bạn đã chọn thanh toán bằng PayPal.");
                strategy = new PaypalPayment("hieutran.dev@example.com", "mysecretpassword");
            } else if ("3".equals(choice)) {
                System.out.println("Bạn đã chọn thanh toán bằng Ví MoMo.");
                strategy = new MoMoPayment("0909123456");
            } else {
                System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
                continue; // Quay lại vòng lặp
            }

            cart.setPaymentStrategy(strategy);
            break; // Thoát vòng lặp khi đã chọn hợp lệ
        }
    }
}
