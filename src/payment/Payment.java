package payment;

import exception.InvalidPaymentException;

public class Payment {

    protected final String paymentId;
    protected final double amount;
    protected final String payerName;
    protected boolean processed;

    public Payment(String paymentId, double amount, String payerName)
            throws InvalidPaymentException {
        validateCommon(paymentId, amount, payerName);
        this.paymentId = paymentId;
        this.amount = amount;
        this.payerName = payerName;
        this.processed = false;
    }

    private void validateCommon(String paymentId, double amount, String payerName)
            throws InvalidPaymentException {
        if (paymentId == null || paymentId.isBlank()) {
            throw new InvalidPaymentException("Payment ID cannot be null or blank.");
        }
        if (amount <= 0) {
            throw new InvalidPaymentException(
                    "Payment amount must be greater than zero. Got: " + amount);
        }
        if (payerName == null || payerName.isBlank()) {
            throw new InvalidPaymentException("Payer name cannot be null or blank.");
        }
    }

    // Process payment
    public void processPayment() throws InvalidPaymentException {
        System.out.println("Processing generic payment of $"
                + String.format("%.2f", amount) + "...");
        processed = true;
    }

    // Generate receipt
    public String generateReceipt() {
        return "----- Receipt -----\n"
                + "Payment ID : " + paymentId + "\n"
                + "Method     : Generic Payment\n"
                + "Payer      : " + payerName + "\n"
                + "Amount     : $" + String.format("%.2f", amount) + "\n"
                + "Status     : " + (processed ? "PAID" : "PENDING") + "\n"
                + "-------------------";
    }

    public String getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPayerName() {
        return payerName;
    }

    public boolean isProcessed() {
        return processed;
    }
}