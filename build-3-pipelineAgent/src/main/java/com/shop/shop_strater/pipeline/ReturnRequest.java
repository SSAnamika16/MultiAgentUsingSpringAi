package com.shop.shop_strater.pipeline;

public record ReturnRequest(
        String orderId,
        String item,
        String reason
) {
}
