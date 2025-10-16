package models;

public record PaymentResponse(
        boolean success,
        String message,
        Payment payment
) {}
