package com.bvd.java_fundamentals.model;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Order {
    public String customerId;
    public String orderId;
    public LocalDate orderDate;
    public String productName;
    public String category;
    public BigDecimal unitPrice;
    public int quantity;



}
