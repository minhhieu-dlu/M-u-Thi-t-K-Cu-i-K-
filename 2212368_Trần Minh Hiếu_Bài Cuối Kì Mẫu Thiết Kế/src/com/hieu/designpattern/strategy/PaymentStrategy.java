package com.hieu.designpattern.strategy;

/**
 * Giao diện (Interface) Strategy
 * Định nghĩa một phương thức chung cho tất cả các thuật toán (chiến lược) thanh toán.
 * Bất kỳ lớp nào muốn trở thành một chiến lược thanh toán cụ thể đều phải triển khai (implement) giao diện này.
 */
public interface PaymentStrategy {
    /**
     * Phương thức thanh toán.
     * @param amount Số tiền cần thanh toán.
     */
    void pay(int amount);
}
