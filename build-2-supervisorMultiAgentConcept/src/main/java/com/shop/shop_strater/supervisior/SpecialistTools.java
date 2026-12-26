package com.shop.shop_strater.supervisior;


import com.shop.shop_strater.specialists.OrdersAgent;
import com.shop.shop_strater.specialists.ProductsAgent;
import com.shop.shop_strater.specialists.ReturnsAgent;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class SpecialistTools {
    //it is exposing every agent as a tool and these tools will use by supervisior to invoke the agent

    private final OrdersAgent ordersAgent;
    private final ReturnsAgent returnsAgent;
    private final ProductsAgent productsAgent;

    public SpecialistTools(OrdersAgent ordersAgent, ReturnsAgent returnsAgent, ProductsAgent productsAgent) {
        this.ordersAgent = ordersAgent;
        this.returnsAgent = returnsAgent;
        this.productsAgent = productsAgent;
    }

    @Tool(description = "Ask the orders specialist about order status, tracking, shipping and delivery")
    public String askOrdersAgent(@ToolParam(description = "The question, including any order id") String question) {
        return ordersAgent.answer(question);
    }

    @Tool(description = "Ask the returns specialist whether an item can be returned, or about refunds and cancellations")
    public String asReturnsAgent(@ToolParam(description = "The question, including any order id") String question) {
        return returnsAgent.answer(question);
    }

    @Tool(description = "Ask the products specialist about product details, prices or stock")
    public String askProductsAgent(@ToolParam(description = "The question, including the product name") String question) {
        return productsAgent.answer(question);
    }






}
