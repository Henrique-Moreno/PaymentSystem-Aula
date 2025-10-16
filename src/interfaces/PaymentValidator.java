package interfaces;

import models.Payment;

public interface PaymentValidator {
    boolean validate(Payment payment);
    String getErrorMessage();
}
