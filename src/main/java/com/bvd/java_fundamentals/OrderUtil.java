package com.bvd.java_fundamentals;

import com.bvd.java_fundamentals.model.Order;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/*
 * Implement the methods below so that the requirements are met.
 */
public class OrderUtil {

    private OrderUtil() {
    }

    //             "O-1001,C-001,2025-10-01, USB-C Cable ,Accessories,9.99,2",
    // retrieve orders from csv lines
    public static List<Order> parseCsvLines(final List<String> lines) {

        if (lines == null || lines.isEmpty())
            return new ArrayList<Order>();

        return lines.stream()
                .map(l -> l.split(","))
                .filter(l -> l.length == 7)
                .map(arr ->
                        Order.builder()
                                .orderId(arr[0].trim())
                                .customerId(arr[1].trim())
                                .orderDate(LocalDate.parse(arr[2]))
                                .productName(arr[3].trim())
                                .category(arr[4].trim())
                                .unitPrice(new BigDecimal(arr[5]))
                                .quantity(Integer.parseInt(arr[6]))
                                .build()
                ).toList();

    }


    // calculate revenue by day
    // revenue = unitPrice * quantity
    public static Map<LocalDate, BigDecimal> revenueByDay(final List<Order> orders) {
        Function<Order, BigDecimal> func = (o) ->
                o.getUnitPrice().multiply(BigDecimal.valueOf(o.getQuantity()));

        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getOrderDate,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                func,
                                BigDecimal::add
                        )
                ));

    }

    // get top "n" products by revenue
    public static List<Map.Entry<String, BigDecimal>> topProductsByRevenue(final List<Order> orders, final int n) {

        var result = new ArrayList<Map.Entry<String, BigDecimal>>();
        Function<Order, BigDecimal> func = o -> o.getUnitPrice().multiply(BigDecimal.valueOf(o.getQuantity()));
        Map<String, BigDecimal> revenueByProduct = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getProductName,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                func,
                                BigDecimal::add
                        )
                ));

        revenueByProduct.entrySet().stream()
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue().reversed())
                .limit(n)
                .forEach(result::add);


        revenueByProduct.entrySet().stream().sorted(Map.Entry.<String,BigDecimal>comparingByValue().reversed())
                .limit(n)
                .forEach(result::add);
        return result;
    }


    // get customers who ordered products from at least "minCategories" different categories
    public static List<String> customersWithCategoryDiversity(final List<Order> orders, final int minCategories) {
//        return orders.stream()
//                .collect(Collectors.groupingBy(
//                        Order::getCustomerId,
//                        Collectors.mapping(Order::getCustomerId, Collectors.toSet())
//                ))
//                .entrySet().stream()
//                .filter(entry -> entry.getValue().size() >= minCategories)
//                .map(Map.Entry::getKey)
//                .collect(Collectors.toList());
        return orders.stream().collect(Collectors.groupingBy(
                Order::getCustomerId,
                Collectors.mapping(Order::getCategory, Collectors.toSet())
        )).entrySet().stream()
                .filter(entry -> entry.getValue().size() >= minCategories)
                .map(Map.Entry::getKey)
                .toList();

    }


    // find the first product containing a given substring (case-insensitive)
    public static Optional<Order> findFirstProductContaining(final List<Order> orders, final String product) {
        return orders.stream()
                .filter(order -> order.getProductName().toLowerCase().contains(product.toLowerCase()))
                .findFirst();
    }

}
