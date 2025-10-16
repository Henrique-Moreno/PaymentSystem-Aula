package services;

import interfaces.PaymentProcessor;
import models.Payment;
import models.PaymentResponse;
import enums.PaymentType;
import enums.PaymentStatus;

public class PixProcessor implements PaymentProcessor {

    @Override
    public PaymentResponse process(Payment payment) {
        Payment approved = new Payment(
                payment.id(),
                payment.amount(),
                payment.type(),
                PaymentStatus.APPROVED,
                payment.customer()
        );

        return new PaymentResponse(
                true,
                "PIX processed instantly",
                approved
        );
    }

    @Override
    public boolean supports(PaymentType type) {
        return type == PaymentType.PIX;
    }
}