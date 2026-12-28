/*
 * Represents how urgently a ticket should be handled.
 *
 *  Each priority has numerical rank.
 *  A higher rank means greater urgency.
*/
public enum TicketPriority {

    LOW(1),
    MEDIUM(2),
    HIGH(3),
    CRITICAL(4);

    // Store the urgency rank.
    private final int rank;

    // Enum constructor.
    TicketPriority(int rank) {
        this.rank = rank;
    }

    // Allow other classes to read the rank.
    public int getRank() {
        return rank;
    }
}