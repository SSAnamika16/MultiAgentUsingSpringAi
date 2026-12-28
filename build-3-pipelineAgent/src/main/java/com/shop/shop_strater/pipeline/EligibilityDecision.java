package com.shop.shop_strater.pipeline;

public record EligibilityDecision(

        Resolution resolution,
        double refundAmount,
        String explanation

) {
}
