/*
 * Signals that a requested ticket does not exist.
*/
public class TicketNotFoundException extends RuntimeException {
    public TicketNotFoundException(int ticketId) {

        super("Ticket #" + ticketId + "was not found.");
    }
}