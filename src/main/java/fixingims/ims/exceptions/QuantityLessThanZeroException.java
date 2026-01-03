package fixingims.ims.exceptions;

public class QuantityLessThanZeroException extends IMSException {
    public QuantityLessThanZeroException() {
        super("Quantity Cannot Be Negative");
    }
}