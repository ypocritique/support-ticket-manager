import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/*
 * In-memory implementation of TicketRepository.
 *
 * Stores tickets in a HashMap.
 * 
 * key = Ticket ID
 * value = Ticket object
 */
public class InMemoryTicketRepository implements TicketRepository {

    /*
     * HashMap stores key-value pairs.
     *
     * 1 -> Ticket #1
     * 2 -> Ticket #2 
     */
    private final Map<Integer, Ticket> tickets = new HashMap<>();

    /*
     * Implement the repository's save operation.
     */
    @Override
    public void save(Ticket ticket) {

        // Reject null values.
        if (ticket == null) {
            throw new IllegalArgumentException(
                    "Ticket cannot be null"
            );
        } 

        // Store the ticket using its ID as the key.
        tickets.put(ticket.getId(), ticket);
    }

    /*
     * Retrieve every ticket.
     */
    @Override
    public List<Ticket> findAll() {
        return new ArrayList<>(tickets.values());
    }

    /*
     * Search for a ticket by ID.
     */
    @Override
    public Optional<Ticket> findById(int id) {

        // get() returns null when the key is absent.
        return Optional.ofNullable(tickets.get(id));
    }
}