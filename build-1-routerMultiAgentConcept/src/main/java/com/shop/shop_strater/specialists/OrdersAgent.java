package com.shop.shop_strater.specialists;




import com.shop.shop_strater.tools.OrderTools;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class OrdersAgent {

    private static final Logger log = LoggerFactory.getLogger(OrdersAgent.class);

    private static final String INSTRUCTIONS = """
            You are the orders specialist for an online shop.
            You answer questions about order status and shipping.
            Always use the lookupOrder tool to get real order details. Never guess.
            If the customer did not give an order ID, ask for it.
            If the message is about anything else, say you can only help with orders.
            keep the answer short and friendly.
            """;

    private final ChatClient chatClient;
    private final OrderTools orderTools;

    public OrdersAgent(ChatClient.Builder chatClientBuilder, OrderTools orderTools) {
        this.chatClient = chatClientBuilder.defaultSystem(INSTRUCTIONS).build();
        this.orderTools = orderTools;
    }

    public String answer(String question) {

        log.info("[OrderAgent] working on: {}", question);
        return chatClient.prompt()
                .user(question)
                .tools(orderTools)
                .call()
                .content();

    }

    //here created separate orderAgent so that, The agent owns its rules and tools. The controller just asks.
    //here The job description, in a text block
    //rules set once, used on every call
    //its own tools
    //the one method callers use
    //any class can inject it


}
