package interfaces;

import models.Payment;
import models.PaymentResponse;
import enums.PaymentType;

public interface PaymentProcessor {
    PaymentResponse process(Payment payment);
    boolean supports(PaymentType type);
}
