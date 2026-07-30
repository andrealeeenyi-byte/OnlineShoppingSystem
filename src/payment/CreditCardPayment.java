package payment;

import exception.InvalidPaymentException;

public class CreditCardPayment extends Payment {

    private final String cardNumber;
    private final String cvv;
    private final String expiryDate; // format: MM/YY

    public CreditCardPayment(String paymentId, double amount, String payerName,
                              String cardNumber, String cvv, String expiryDate)
            throws InvalidPaymentException {
        super(paymentId, amount, payerName);
        validateCardDetails(cardNumber, cvv, expiryDate);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }

    private void validateCardDetails(String cardNumber, String cvv, String expiryDate)
            throws InvalidPaymentException {
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            throw new InvalidPaymentException(
                    "Card number must be exactly 16 digits.");
        }
        if (cvv == null || !cvv.matches("\\d{3,4}")) {
            throw new InvalidPaymentException("CVV must be 3 or 4 digits.");
        }
        if (expiryDate == null || !expiryDate.matches("(0[1-9]|1[0-2])/\\d{2}")) {
            throw new InvalidPaymentException(
                    "Expiry date must be in MM/YY format.");
        }
    }

    @Override
    public void processPayment() throws InvalidPaymentException {
        // In a real system this would call a payment gateway / bank API.
        // Here we simulate the channel-specific processing step.
        System.out.println("Charging $" + String.format("%.2f", amount)
                + " to card ending in " + maskedCardNumber() + "...");
        processed = true;
    }

    @Override
    public String generateReceipt() {
        return "----- Receipt -----\n"
                + "Payment ID : " + paymentId + "\n"
                + "Method     : Credit Card\n"
                + "Payer      : " + payerName + "\n"
                + "Card       : " + maskedCardNumber() + "\n"
                + "Amount     : $" + String.format("%.2f", amount) + "\n"
                + "Status     : " + (processed ? "PAID" : "PENDING") + "\n"
                + "-------------------";
    }

    private String maskedCardNumber() {
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}