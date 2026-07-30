package payment;

import exception.InvalidPaymentException;
import java.util.ArrayList;
import java.util.List;
import payment.CashOnDelivery;
import payment.CreditCardPayment;
import payment.EWalletPayment;
import payment.Payment;

public class TestPayment {

    public static void main(String[] args) {
        List<Payment> payments = new ArrayList<>();

        // Build a batch of valid payments of different types.
        // Each constructor may throw InvalidPaymentException, so each
        // creation attempt is wrapped individually - one bad entry
        // shouldn't stop the rest of the batch from being built.
        tryAdd(payments, () -> new CreditCardPayment(
                "PMT-001", 149.99, "Ana Reyes",
                "4111111111111111", "123", "09/27"));

        tryAdd(payments, () -> new EWalletPayment(
                "PMT-002", 59.50, "Ben Cruz",
                "GCash", "0917-555-1234"));

        tryAdd(payments, () -> new CashOnDelivery(
                "PMT-003", 89.00, "Carla Diaz",
                "123 Mabini St, Quezon City"));

        // Deliberately invalid: card number is too short.
        tryAdd(payments, () -> new CreditCardPayment(
                "PMT-004", 20.00, "Deo Santos",
                "4111", "123", "05/26"));

        System.out.println("\n=== Processing " + payments.size() + " valid payment(s) ===\n");

        for (Payment payment : payments) {
            try {
                payment.processPayment();       // polymorphic dispatch
                System.out.println(payment.generateReceipt());
            } catch (InvalidPaymentException e) {
                System.out.println("Could not process payment "
                        + payment.getPaymentId() + ": " + e.getMessage());
            }
            System.out.println();
        }
    }

    /**
     * Small functional-interface helper so each payment's construction
     * (which may throw InvalidPaymentException) can be attempted
     * independently, with failures logged instead of aborting the batch.
     */
    private interface PaymentSupplier {
        Payment get() throws InvalidPaymentException;
    }

    private static void tryAdd(List<Payment> payments, PaymentSupplier supplier) {
        try {
            payments.add(supplier.get());
        } catch (InvalidPaymentException e) {
            System.out.println("Skipping invalid payment: " + e.getMessage());
        }
    }
}