package com.shop.shop_strater.pipeline;

public record PipelineResult(

        ReturnRequest returnRequest,
        ReasonCheck reasonCheck,
        EligibilityDecision decision,
        CustomerReply reply

) {
}
