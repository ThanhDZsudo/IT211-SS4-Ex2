package com.example.it211_ss4_ex2.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders") // Cấu hình endpoint gốc
public class OrderController {

    // Khai báo Model Order
    static class Order {
        private String orderId;
        private String customerName;
        private String address;
        private String productId;
        private int quantity;

        // Constructor rỗng bắt buộc phải có để Jackson mapping dữ liệu JSON
        public Order() {}

        // Getters và Setters
        public String getOrderId() { return orderId; }
        public void setOrderId(String orderId) { this.orderId = orderId; }

        public String getCustomerName() { return customerName; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }

        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }

        public String getProductId() { return productId; }
        public void setProductId(String productId) { this.productId = productId; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }

    // Triển khai phương thức POST
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order newOrder) {
        // 1. Tự động sinh orderId duy nhất bằng UUID
        String generatedId = UUID.randomUUID().toString();
        newOrder.setOrderId(generatedId);

        // 2. (Thực tế ở bước này bạn sẽ gọi Service/Repository để lưu newOrder vào Database)

        // 3. Trả về đối tượng Order hoàn chỉnh (đã có ID) kèm mã trạng thái 201 Created
        return new ResponseEntity<>(newOrder, HttpStatus.CREATED);
    }
}