import java.util.List;

/* 
 * Tests the in-memory repository implementation.
 * 
 * keep this file in the unnamed package, consistent with the existing project.
 */
public class TicketRepositoryTest {

    public static void main(String[] args) {

        testSaveAndFind();
        testMissingTicket();
        testReplaceById();

        System.out.println("All repository tests passed!");

    }

    /*
     * Test saving and retrieving a ticket.
    */
   private static void testSaveAndFind() {

        TicketRepository repository = new InMemoryTicketRepository();

        Customer customer = new Customer(
            1, "Zozo Roro", "zozo@example.com");

        Ticket ticket = new Ticket(
                1,
                "Zozo Roro",
                "zozo@example.com",
                customer
        );

        repository.save(ticket);

        Ticket found = repository.findById(1).orElseThrow();

        check(found == ticket, "Repository should return the saved object");

        List<Ticket> tickets = repository.findAll();

        check(tickets.size() == 1, "Repository should contain one ticket");
   }

   /*
    * Test searching for a nonexistent ticket.
   */
   private static void testMissingTicket() {

        TicketRepository repository = new InMemoryTicketRepository();

        check(
            repository.findById(999).isEmpty(), "unknown ticket should not exist"
        );
   }

   /*
    * HashMap.put replaces the value associated with an existing key.
   */
   private static void testReplaceById() {

        TicketRepository repository = new InMemoryTicketRepository();

        Customer customer = new Customer(
            1, "Zozo Roro", "zozo@example.com");

        Ticket first = new Ticket(
            1, "Cannot login", "Password rejected", customer);

        Ticket replacement = new Ticket(
            1, "Cannot access dashboard", "Dashboard unavailable", customer);

        repository.save(first);
        repository.save(replacement);

        check(
                repository.findAll().size() == 1,
                "Saving the same ID should replace the ticket"
        );

        check(
                repository.findById(1).orElseThrow() == replacement,
                "Repository should contain the replacement object"
        );
   }

   private static void check(boolean condition, String message) {

        if (!condition) {
            throw new AssertionError(message);
        }
   }
}