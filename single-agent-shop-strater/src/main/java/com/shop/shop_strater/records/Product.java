package com.shop.shop_strater.records;

public record Product(
        String name,
        double price,
        int inStock,
        int maxPerOrder,
        String description
) {
}
