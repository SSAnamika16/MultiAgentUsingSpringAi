package com.shop.shop_strater.pipeline;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class IntakeAgent {

    private static final Logger log = LoggerFactory.getLogger(IntakeAgent.class);

    private static final String INSTRUCTIONS = """
            you read return requests sent to an online shop.
            Pull out the order ID (like 0-1002), the item and the reason for the order ID
            If the customer did not give an order ID, set orderId to null, Never guess
            """;

    private final ChatClient chatClient;

    public IntakeAgent(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.defaultSystem(INSTRUCTIONS).build();
    }

    public ReturnRequest read(String message) {
        ReturnRequest request = chatClient.prompt()
                .user(message)
                .call()
                .entity(ReturnRequest.class);

        log.info("[IntakeAgent] {}", request);
        return request;
    }


}
