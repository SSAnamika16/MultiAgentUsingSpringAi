package com.shop.shop_strater.pipeline;

public record ReasonCheck(
        Resolution resolution,
        ReasonType type,
        String explanation

) {
}
