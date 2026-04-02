package edu.ecommerce;

public class Order {
    private String orderId;
    private String customerName;
    private double total;

    public Order() {
    }

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.total = 0;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    // Method hitungTotal yang menjumlahkan seluruh subtotal
    public double hitungTotal(OrderItem[] items) {
        total = 0;
        for (OrderItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    // Method tampilkanRincian yang menampilkan rincian pesanan
    public void tampilkanRincian(OrderItem[] items) {
        System.out.println("=== RINCIAN PESANAN ===");
        System.out.println("Order ID       : " + orderId);
        System.out.println("Nama Customer  : " + customerName);
        System.out.println();
        System.out.println("Item Pesanan:");
        System.out.println("----------------------------------------");

        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + ". " + items[i].getProductName());
            System.out.println("   Harga      : Rp " + String.format("%,.0f", items[i].getPrice()));
            System.out.println("   Quantity   : " + items[i].getQuantity());
            System.out.println("   Subtotal   : Rp " + String.format("%,.0f", items[i].getSubtotal()));
            System.out.println();
        }

        System.out.println("----------------------------------------");
        System.out.println("TOTAL PESANAN  : Rp " + String.format("%,.0f", total));
    }

    // Inner class OrderItem
    public static class OrderItem {
        private String productName;
        private double price;
        private int quantity;

        public OrderItem() {
        }

        public OrderItem(String productName, double price, int quantity) {
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        // Method getSubtotal
        public double getSubtotal() {
            return price * quantity;
        }
    }
}
