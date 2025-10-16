package enums;

public enum PaymentType {
    CREDIT_CARD("Credit Card", 1.5),
    DEBIT_CARD("Debit Card", 0.5),
    PIX("PIX", 0.0),
    BANK_SLIP("Bank Slip", 2.0);

    private final String description;
    private final double feePercentage;

    PaymentType(String description, double feePercentage) {
        this.description = description;
        this.feePercentage = feePercentage;
    }

    public String getDescription() {
        return description;
    }

    public double getFeePercentage() {
        return feePercentage;
    }

    public double calculateFee(double amount) {
        return amount * (feePercentage / 100);
    }
}
