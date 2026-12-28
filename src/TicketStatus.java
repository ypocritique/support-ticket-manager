/*
 * Represents the lifecycle state of a support ticket.
 *
 * A ticket can have exactly one of these statuses.
*/
public enum TicketStatus {

    OPEN,
    IN_PROGRESS,
    RESOLVED,
    CLOSED
}