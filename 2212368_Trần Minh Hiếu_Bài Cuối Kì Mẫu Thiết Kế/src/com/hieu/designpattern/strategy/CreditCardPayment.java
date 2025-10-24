package com.hieu.designpattern.strategy;

/**
 * Lớp ConcreteStrategy 1
 * Triển khai một chiến lược thanh toán cụ thể: Thanh toán bằng Thẻ tín dụng.
 * Lớp này cài đặt giao diện PaymentStrategy và cung cấp logic riêng cho phương thức pay().
 */
public class CreditCardPayment implements PaymentStrategy {
    private String name;
    private String cardNumber;
    private String cvv;
    private String dateOfExpiry;

    /**
     * Constructor để khởi tạo thông tin thẻ.
     * @param name Tên chủ thẻ.
     * @param cardNumber Số thẻ.
     * @param cvv Mã CVV.
     * @param dateOfExpiry Ngày hết hạn.
     */
    public CreditCardPayment(String name, String cardNumber, String cvv, String dateOfExpiry) {
        this.name = name;
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.dateOfExpiry = dateOfExpiry;
    }

    /**
     * Cài đặt chi tiết cho việc thanh toán bằng thẻ tín dụng.
     * @param amount Số tiền cần thanh toán.
     */
    @Override
    public void pay(int amount) {
        System.out.println("--------------------------------------------------");
        System.out.println("Đang thực hiện thanh toán " + amount + " VND bằng Thẻ Tín Dụng.");
        System.out.println("Chủ thẻ: " + name);
        System.out.println("Số thẻ: " + cardNumber);
        System.out.println("CVV: " + cvv);
        System.out.println("Ngày hết hạn: " + dateOfExpiry);
        System.out.println("Thanh toán thành công!");
        System.out.println("--------------------------------------------------");
    }
}
