package payment;

import exception.InvalidPaymentException;

/**
 * Abstract base class for all payment types.
 *
 * Holds the data and validation logic common to every payment method
 * (an id, an amount, and a payer name), and declares two abstract
 * methods that every subclass MUST implement in its own way:
 *
 *   - processPayment(): the actual mechanics of taking the payment
 *   - generateReceipt(): a human-readable receipt string
 *
 * Because these methods are abstract here and overridden differently
 * in each subclass, code that only knows about "a Payment" can still
 * call payment.processPayment() and get the correct, type-specific
 * behaviour at runtime. That is runtime polymorphism.
 */
public abstract class Payment {

    protected final String paymentId;
    protected final double amount;
    protected final String payerName;
    protected boolean processed;

    protected Payment(String paymentId, double amount, String payerName)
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
     * Attempt to process the payment. Each subclass overrides this with
     * logic appropriate to its payment channel, and may throw
     * InvalidPaymentException if channel-specific data is invalid.
     */
    public abstract void processPayment() throws InvalidPaymentException;

    /**
     * Produce a receipt string. Each subclass overrides this to include
     * channel-specific details (masked card number, wallet provider, etc).
     */
    public abstract String generateReceipt();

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