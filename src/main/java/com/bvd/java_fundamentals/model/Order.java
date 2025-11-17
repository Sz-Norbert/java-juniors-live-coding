package com.bvd.java_fundamentals.model;

import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class Order {
    public String customerId;
    public String orderId;
    public LocalDate orderDate;
    public String productName;
    public String category;
    public BigDecimal unitPrice;
    public int quantity;

    public Order(String customerId, String orderId, LocalDate orderDate, String productName, String category, BigDecimal unitPrice, int quantity) {
        this.customerId = customerId;
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.productName = productName;
        this.category = category;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }


}
