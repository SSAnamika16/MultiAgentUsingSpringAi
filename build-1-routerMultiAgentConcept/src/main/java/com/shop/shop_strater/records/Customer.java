package com.shop.shop_strater.records;

public record Customer(
        String id,
        String name,
        String email,
        boolean vip
) {
}

