package fixingims.ims.exceptions;

public class EmptyDescriptionException extends IMSException {
    public EmptyDescriptionException() {
        super("Input Cannot Be Empty");
    }
}

