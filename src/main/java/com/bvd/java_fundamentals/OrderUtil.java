package com.bvd.java_fundamentals;

import com.bvd.java_fundamentals.model.Order;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/*
 * Implement the methods below so that the requirements are met.
 */
public class OrderUtil {

    private OrderUtil() {
    }

    // retrieve orders from csv lines
    public static List<Order> parseCsvLines(final List<String> lines) {
        return lines.stream()

                .map(l -> l.split(","))
                .filter(l -> l.length > 2)
                .map(arr ->
                        new Order(
                        arr[0],
                        arr[1],
                        LocalDate.parse(arr[2]),
                        arr[3],
                        arr[4],
                        new BigDecimal(arr[5]),
                                Integer.parseInt(arr[6])

                ))
                .toList();
    }


    // calculate revenue by day
    // revenue = unitPrice * quantity
    public static Map<LocalDate, BigDecimal> revenueByDay(final List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getOrderDate,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                order -> order.getUnitPrice().multiply(BigDecimal.valueOf(order.getQuantity())),
                                BigDecimal::add
                        )
                ));
        }

    // get top "n" products by revenue
    public static List<Map.Entry<String, BigDecimal>> topProductsByRevenue(final List<Order> orders, final int n) {

        var result = new ArrayList<Map.Entry<String, BigDecimal>>();

        Map<String, BigDecimal> revenueByProduct = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getProductName,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                order -> order.getUnitPrice().multiply(BigDecimal.valueOf(order.getQuantity())),
                                BigDecimal::add
                        )
                ));

        revenueByProduct.entrySet().stream()
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue().reversed())
                .limit(n)
                .forEach(result::add);
        return result;
    }



    // get customers who ordered products from at least "minCategories" different categories
    public static List<String> customersWithCategoryDiversity(final List<Order> orders, final int minCategories) {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCustomerId,
                        Collectors.mapping(Order::getCustomerId, Collectors.toSet())
                ))
                .entrySet().stream()
                .filter(entry -> entry.getValue().size() >= minCategories)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

   }


    // find the first product containing a given substring (case-insensitive)
    public static Optional<Order> findFirstProductContaining(final List<Order> orders, final String product) {
        return orders.stream()
                .filter(order -> order.getProductName().toLowerCase().contains(product.toLowerCase()))
                .findFirst();
    }

}
