package com.shop.shop_strater.supervisior;


import com.shop.shop_strater.specialists.OrdersAgent;
import com.shop.shop_strater.specialists.ProductsAgent;
import com.shop.shop_strater.specialists.ReturnsAgent;
import org.springframework.stereotype.Component;

@Component
public class SpecialistTools {

    private final OrdersAgent ordersAgent;
    private final ReturnsAgent returnsAgent;
    private final ProductsAgent productsAgent;

    public SpecialistTools(OrdersAgent ordersAgent, ReturnsAgent returnsAgent, ProductsAgent productsAgent) {
        this.ordersAgent = ordersAgent;
        this.returnsAgent = returnsAgent;
        this.productsAgent = productsAgent;
    }


}
