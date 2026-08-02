package payment;

import exception.InvalidPaymentException;

public class CashOnDelivery extends Payment {

    private final String deliveryAddress;

    public CashOnDelivery(String paymentId, double amount, String payerName, String deliveryAddress) 
                         throws InvalidPaymentException {
        super(paymentId, amount, payerName);
        validateAddress(deliveryAddress);
        this.deliveryAddress = deliveryAddress;
    }

    // Delivery address
    private void validateAddress(String deliveryAddress) throws InvalidPaymentException {
        if (deliveryAddress == null || deliveryAddress.isBlank()) {
            throw new InvalidPaymentException("Delivery address cannot be blank.");
        }
    }

    // Process payment
    public void processPayment() throws InvalidPaymentException {
        System.out.println("Order confirmed. $" + String.format("%.2f", amount)
                + " to be collected on delivery at: " + deliveryAddress);
        processed = true;
    }

    // Generate receipt
    public String generateReceipt() {
        return "----- Receipt -----\n"
                + "Payment ID : " + paymentId + "\n"
                + "Method     : Cash on Delivery\n"
                + "Payer      : " + payerName + "\n"
                + "Address    : " + deliveryAddress + "\n"
                + "Amount     : $" + String.format("%.2f", amount) + "\n"
                + "Status     : " + (processed ? "CONFIRMED (collect on delivery)" : "PENDING") + "\n"
                + "-------------------";
    }
}