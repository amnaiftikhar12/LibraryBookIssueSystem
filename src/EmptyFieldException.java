/** Thrown when a required field is left empty. */
public class EmptyFieldException extends Exception {
    public EmptyFieldException(String fieldName) {
        super(fieldName + " cannot be empty!");
    }
}