package com.shop.shop_strater.pipeline;


import com.shop.shop_strater.shop.Order;
import com.shop.shop_strater.shop.ShopData;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/pipeline")
public class PipelineController {

    private final IntakeAgent intakeAgent;
    private final ShopData shopData;

    public PipelineController(IntakeAgent intakeAgent, ShopData shopData) {
        this.intakeAgent = intakeAgent;
        this.shopData = shopData;
    }

    @GetMapping("/return")
    public PipelineResult processResult(@RequestParam String message) {
        ReturnRequest request = intakeAgent.read(message);
        if(request.orderId() == null || request.orderId().isBlank()) {
            CustomerReply askForId = new CustomerReply(
                    "We need your order ID",
                    "Happy to help with your return. Could you please share your Order ID? It looks like 0-1002"
            );
            return new PipelineResult(request, null, null, askForId);
        }

        Optional<Order> order = shopData.findOrder(request.orderId());
        if(order.isEmpty()) {
            CustomerReply notFound = new CustomerReply(
                    "We couldn't find that order",
                    "We couldn't find order " + request.orderId() + ". Could you check the order ID and send it again?");
            return new PipelineResult(request, null, null, notFound);
        }

        return new PipelineResult(request, null, null, null);

    }


}