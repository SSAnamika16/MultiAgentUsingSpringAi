package com.shop.shop_strater.shop;


import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
public class ShopData {

    private final List<Customer> customers = List.of(
            new Customer("C-1", "Ava Patel", "ava@gmail.com", true),
            new Customer("C-2", "Ben Patel", "ben@gmail.com", true)
    );

    private final List<Order> orders = List.of(
            new Order("0-1001", "C-1", "Wireless headphones", 89809, "Shipping", LocalDate.of(2026, 12, 12)),
            new Order("0-1002", "C-2", "Running Shoes", 898109, "Pending", LocalDate.of(2026, 12, 12)),
            new Order("0-1003", "C-3", "Coffee Maker", 892809, "Delivered", LocalDate.of(2026, 10, 12)),
            new Order("0-1004", "C-4", "Yoga Mat", 898019, "Pending", LocalDate.of(2026, 12, 12)),
            new Order("0-1005", "C-5", "Laptop", 898709, "Pending", LocalDate.of(2026, 12, 12))
    );

    private final List<Product> products = List.of(
            new Product("Wireless Headphones", 129.99, 12, 2, "Unique product" ),
            new Product("Running Shoes", 89.50, 0, 2, "Best product" ),
            new Product("Coffee Maker", 59.00, 5, 2, "New Launch" ),
            new Product("Yoga Mat", 25.00, 40, 10, "Comfortable" ),
            new Product("Laptop", 1200.00, 3, 1, "New Features" )
    );

            public Optional<Customer> findCustomer(String customerId) {
                 return customers.stream()
                .filter(customer -> customer.id().equalsIgnoreCase(customerId.trim()))
                .findFirst();
            }


            public Optional<Order> findOrder(String orderId) {
                 return orders.stream()
                .filter(order -> order.id().equalsIgnoreCase(orderId.trim()))
                .findFirst();
            }


            public Optional<Product> findProduct(String name) {
                String search = name.trim().toLowerCase();
                return products.stream()
                        .filter(product -> product.name().toLowerCase().contains(name))
                        .findFirst();
            }




}
