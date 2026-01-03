package fixingims.ims.exceptions;

public class InvalidInputException extends IMSException {
    public InvalidInputException() {
        super("Only name, description, quantity or price  can be updated");
    }
}
