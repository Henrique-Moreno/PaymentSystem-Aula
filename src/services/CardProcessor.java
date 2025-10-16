package services;

import interfaces.PaymentProcessor;
import models.Payment;
import models.PaymentResponse;
import enums.PaymentType;
import enums.PaymentStatus;

public class CardProcessor implements PaymentProcessor {

    @Override
    public PaymentResponse process(Payment payment) {
        if (payment.amount() > 10000) {
            Payment updated = new Payment(
                    payment.id(),
                    payment.amount(),
                    payment.type(),
                    PaymentStatus.DECLINED,
                    payment.customer()
            );
            return new PaymentResponse(
                    false,
                    "Amount exceeds allowed limit",
                    updated
            );
        }

        Payment approved = new Payment(
                payment.id(),
                payment.amount(),
                payment.type(),
                PaymentStatus.APPROVED,
                payment.customer()
        );

        return new PaymentResponse(
                true,
                "Payment processed successfully",
                approved
        );
    }

    @Override
    public boolean supports(PaymentType type) {
        return type == PaymentType.CREDIT_CARD || type == PaymentType.DEBIT_CARD;
    }
}
