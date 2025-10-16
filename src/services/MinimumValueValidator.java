package services;

import interfaces.PaymentValidator;
import models.Payment;

public class MinimumValueValidator implements PaymentValidator {
    private static final double MINIMUM_AMOUNT = 5.0;
    private String errorMessage;

    @Override
    public boolean validate(Payment payment) {
        if (payment.amount() < MINIMUM_AMOUNT) {
            errorMessage = "Minimum amount is $" + MINIMUM_AMOUNT;
            return false;
        }
        return true;
    }

    @Override
    public String getErrorMessage() {
        return errorMessage;
    }
}
