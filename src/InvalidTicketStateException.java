/*
 * Signals an invalid ticket lifecycle operation.
*/
public class InvalidTicketStateException extends RuntimeException {

    public InvalidTicketStateException(String message) {

        super(message);
    }
}