package com.hieu.designpattern.strategy;

/**
 * Lớp ConcreteStrategy 3
 * Triển khai một chiến lược thanh toán cụ thể: Thanh toán bằng Ví MoMo.
 * Đây là một ví dụ cho thấy việc mở rộng hệ thống dễ dàng như thế nào.
 */
public class MoMoPayment implements PaymentStrategy {
    private String phoneNumber;

    /**
     * Constructor để khởi tạo thông tin ví MoMo.
     * @param phoneNumber Số điện thoại liên kết với ví.
     */
    public MoMoPayment(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Cài đặt chi tiết cho việc thanh toán bằng MoMo.
     * @param amount Số tiền cần thanh toán.
     */
    @Override
    public void pay(int amount) {
        System.out.println("--------------------------------------------------");
        System.out.println("Đang thực hiện thanh toán " + amount + " VND bằng Ví MoMo.");
        System.out.println("Số điện thoại liên kết: " + phoneNumber);
        System.out.println("Vui lòng xác nhận giao dịch trên ứng dụng MoMo.");
        System.out.println("Thanh toán thành công!");
        System.out.println("--------------------------------------------------");
    }
}
