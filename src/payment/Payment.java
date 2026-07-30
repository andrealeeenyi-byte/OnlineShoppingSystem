package payment;

import exception.InvalidPaymentException;

/**
 * Base class for all payment types.
 *
 * Holds the data and validation logic common to every payment method
 * (an id, an amount, and a payer name), and provides default versions
 * of processPayment() and generateReceipt(). Each subclass overrides
 * these two methods with its own version.
 *
 * Because these methods are overridden differently in each subclass,
 * code that only knows about "a Payment" can still call
 * payment.processPayment() and get the correct, type-specific
 * behaviour at runtime. That is runtime polymorphism.
 */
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

    /**
     * Validation shared by every payment type. Subclasses call this
     * (via the constructor chain) and then add their own extra checks
     * on top of it.
     */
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

    /**
     * Default processing behaviour. Subclasses override this with logic
     * appropriate to their own payment channel (credit card, e-wallet,
     * cash on delivery, etc).
     */
    public void processPayment() throws InvalidPaymentException {
        System.out.println("Processing generic payment of $"
                + String.format("%.2f", amount) + "...");
        processed = true;
    }

    /**
     * Default receipt text. Subclasses override this to include
     * channel-specific details (masked card number, wallet provider, etc).
     */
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