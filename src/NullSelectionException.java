/** Thrown when no book category or book type is selected. */
public class NullSelectionException extends Exception {
    public NullSelectionException(String message) {
        super(message);
    }
}