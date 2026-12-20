/** Thrown when a date is badly formatted or the return date is before the issue date. */
public class InvalidDateException extends Exception {
    public InvalidDateException(String message) {
        super(message);
    }
}