/** Thrown when the roll number contains alphabets or has an invalid format. */
public class InvalidRollNumberException extends Exception {
    public InvalidRollNumberException(String message) {
        super(message);
    }
}