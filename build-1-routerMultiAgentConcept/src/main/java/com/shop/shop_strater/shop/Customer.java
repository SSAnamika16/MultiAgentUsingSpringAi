package com.shop.shop_strater.shop;

public record Customer(
        String id,
        String name,
        String email,
        boolean vip
) {
}

