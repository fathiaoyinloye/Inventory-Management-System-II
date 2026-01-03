package fixingims.ims.exceptions;

public class QuantityIsGreaterThanZeroException extends IMSException {
    public QuantityIsGreaterThanZeroException() {
        super("Product that it quantity is greater than zero cannot be deleted");
    }
}
