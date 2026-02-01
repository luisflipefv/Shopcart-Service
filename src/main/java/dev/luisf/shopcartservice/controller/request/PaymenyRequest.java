package dev.luisf.shopcartservice.controller.request;

import dev.luisf.shopcartservice.entity.PaymentMethod;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymenyRequest {
    private PaymentMethod paymentMethod;
}
