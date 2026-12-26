package com.shop.shop_strater.shop;

public record Product(
        String name,
        double price,
        int inStock,
        int maxPerOrder,
        String description
) {
}
