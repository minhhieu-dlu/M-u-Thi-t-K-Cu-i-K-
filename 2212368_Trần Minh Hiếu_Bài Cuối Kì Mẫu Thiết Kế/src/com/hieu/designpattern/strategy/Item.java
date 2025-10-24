package com.hieu.designpattern.strategy;

/**
 * Lớp đại diện cho một mặt hàng trong cửa hàng.
 * Mỗi mặt hàng có tên và giá.
 */
public class Item {
    private String name;
    private int price;

    public Item(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + ": " + price + " VND";
    }
}
