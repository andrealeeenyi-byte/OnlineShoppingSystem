package payment;

import exception.InvalidPaymentException;

public class EWalletPayment extends Payment {

    private final String walletProvider; // e.g. "GCash", "PayPal", "GrabPay"
    private final String walletId;       // account/phone/email identifier

    public EWalletPayment(String paymentId, double amount, String payerName,
                           String walletProvider, String walletId)
            throws InvalidPaymentException {
        super(paymentId, amount, payerName);
        validateWalletDetails(walletProvider, walletId);
        this.walletProvider = walletProvider;
        this.walletId = walletId;
    }

    // EWallet Details
    private void validateWalletDetails(String walletProvider, String walletId)
            throws InvalidPaymentException {
        if (walletProvider == null || walletProvider.isBlank()) {
            throw new InvalidPaymentException("Wallet provider must be specified.");
        }
        if (walletId == null || walletId.isBlank()) {
            throw new InvalidPaymentException("Wallet ID cannot be blank.");
        }
    }

    // Process payment
    public void processPayment() throws InvalidPaymentException {
        // Simulate calling the e-wallet provider's API.
        System.out.println("Requesting $" + String.format("%.2f", amount)
                + " from " + walletProvider + " account " + walletId + "...");
        processed = true;
    }

    // Generate receipt
    public String generateReceipt() {
        return "----- Receipt -----\n"
                + "Payment ID : " + paymentId + "\n"
                + "Method     : E-Wallet (" + walletProvider + ")\n"
                + "Payer      : " + payerName + "\n"
                + "Wallet ID  : " + walletId + "\n"
                + "Amount     : $" + String.format("%.2f", amount) + "\n"
                + "Status     : " + (processed ? "PAID" : "PENDING") + "\n"
                + "-------------------";
    }
}