package exceptions;

public class QuantityLessThanOneException extends IMSException {
    public QuantityLessThanOneException() {
        super("Quantity Cannot Be Less Than One");
    }
}