package exception;

/**
 * Thrown when payment data fails validation - e.g. a non-positive amount,
 * a malformed card number, or a missing delivery address.
 *
 * This is a checked exception (extends Exception, not RuntimeException)
 * because callers of processPayment() are expected to know, at compile
 * time, that payment processing can fail and must handle it explicitly
 * (either with try/catch or by declaring "throws" further up the chain).
 */
public class InvalidPaymentException extends Exception {

    public InvalidPaymentException(String message) {
        super(message);
    }

    public InvalidPaymentException(String message, Throwable cause) {
        super(message, cause);
    }
}