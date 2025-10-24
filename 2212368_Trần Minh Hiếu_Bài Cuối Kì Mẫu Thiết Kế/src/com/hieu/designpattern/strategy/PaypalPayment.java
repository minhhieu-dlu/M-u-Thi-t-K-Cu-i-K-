package com.hieu.designpattern.strategy;

/**
 * Lớp ConcreteStrategy 2
 * Triển khai một chiến lược thanh toán cụ thể: Thanh toán bằng PayPal.
 * Lớp này cũng cài đặt giao diện PaymentStrategy và cung cấp logic riêng.
 */
public class PaypalPayment implements PaymentStrategy {
    private String emailId;
    private String password;

    /**
     * Constructor để khởi tạo thông tin tài khoản PayPal.
     * @param email Email đăng nhập.
     * @param pwd Mật khẩu.
     */
    public PaypalPayment(String email, String pwd) {
        this.emailId = email;
        this.password = pwd;
    }

    /**
     * Cài đặt chi tiết cho việc thanh toán bằng PayPal.
     * @param amount Số tiền cần thanh toán.
     */
    @Override
    public void pay(int amount) {
        System.out.println("--------------------------------------------------");
        System.out.println("Đang thực hiện thanh toán " + amount + " VND bằng PayPal.");
        System.out.println("Tài khoản: " + emailId);
        System.out.println("Xác thực với mật khẩu: " + password.replaceAll(".", "*"));
        System.out.println("Xác thực thành công.");
        System.out.println("Thanh toán thành công!");
        System.out.println("--------------------------------------------------");
    }
}
