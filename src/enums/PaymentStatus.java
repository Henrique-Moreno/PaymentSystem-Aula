package enums;

public enum PaymentStatus {
    PENDING("Awaiting processing"),
    APPROVED("Payment approved"),
    DECLINED("Payment declined"),
    CANCELLED("Payment cancelled");

    private final String description;

    PaymentStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
