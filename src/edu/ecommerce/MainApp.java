package edu.ecommerce;

import edu.ecommerce.Order.OrderItem;

public class MainApp {
    public static void main(String[] args) {
        // Membuat objek Order
        Order order = new Order("ORD-001", "John Doe");

        // Membuat minimal 3 OrderItem
        OrderItem[] items = new OrderItem[3];

        items[0] = new OrderItem("Laptop ASUS ROG", 15000000, 1);
        items[1] = new OrderItem("Mouse Gaming Logitech", 500000, 2);
        items[2] = new OrderItem("Keyboard Mechanical", 1200000, 1);

        // Menghitung total pesanan
        order.hitungTotal(items);

        // Menampilkan rincian pesanan
        order.tampilkanRincian(items);
    }
}
