/**
 * Custom exceptions for Stack overflow and underflow conditions.
 * Only StackFullException is public to allow combined storage in one file.
 */
public class StackFullException extends Exception {
    public StackFullException(String mitteilung) {
        super(mitteilung);
    }
}

class StackEmptyException extends Exception {
    public StackEmptyException(String mitteilung) {
        super(mitteilung);
    }
}