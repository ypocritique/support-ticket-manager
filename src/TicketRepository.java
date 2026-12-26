import java.util.List;
import java.util.Optional;

/*
 * Contract for storing and retrieving tickets.
 *
 * An interface describes WHAT operations are available, without specifying how storage works.
*/
public interface TicketRepository {

    // Save a ticket.
    void save(Ticket ticket);

    // Retrieve every stored ticket.
    List<Ticket> findAll();

    // Search for a ticket by ID.
    Optional<Ticket> findById(int id);
}