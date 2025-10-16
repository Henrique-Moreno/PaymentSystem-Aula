package models;

import enums.PaymentType;
import enums.PaymentStatus;

public record Payment(
        String id,
        double amount,
        PaymentType type,
        PaymentStatus status,
        String customer
) {
    public Payment {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (customer == null || customer.isBlank()) {
            throw new IllegalArgumentException("Customer cannot be empty");
        }
    }

    public double calculateTotalAmount() {
        double fee = type.calculateFee(amount);
        return amount + fee;
    }

    public String formatSummary() {
        return String.format("""
            Payment #%s
            Customer: %s
            Type: %s
            Amount: $%.2f
            Fee: $%.2f
            Total: $%.2f
            Status: %s
            """,
                id, customer, type.getDescription(),
                amount, type.calculateFee(amount), calculateTotalAmount(),
                status.getDescription()
        );
    }
}
