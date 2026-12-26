package com.shop.shop_strater.router;

public record RouterResponse(

        Category routedTo,
        String reason,
        String answer

) {
}
