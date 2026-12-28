import java.util.List;
/*
 * Day 5 automated tests.
 *
 * Tests business behavior without using ConsoleUI.
*/
public class Day5Test {

    public static void main(String[] args) {

        testFiltering();
        testPrioritySorting();
        testMissingTicket();
        testClosedTicketCannotReopen();

        System.out.println("All Day 5 tests passed!");
    }

    private static TicketService newService() {

        return new TicketService(
                new InMemoryTicketRepository()
        );
    }

    private static void testFiltering() {

        TicketService service = newService();

        Customer customer = service.createCustomer(
                "Zozo Roro",
                "zozo@example.com"
        );

        Ticket first = service.createTicket(
                "Cannot login",
                "Authentication fails",
                customer.getId(),
                TicketPriority.HIGH
        );

        Ticket second = service.createTicket(
                "Missing invoice",
                "Invoice unavailable",
                customer.getId(),
                TicketPriority.LOW
        );

        service.changeTicketStatus(
                second.getId(),
                TicketStatus.IN_PROGRESS
        );

        List<Ticket> openTickets = 
                service.findTicketsByStatus(TicketStatus.OPEN);

        check(openTickets.size() == 1,
                "Only one ticket should be OPEN");

        check(openTickets.get(0) == first,
                "The OPEN ticket should be the first ticket");
    }

    private static void testPrioritySorting() {
        TicketService service = newService();

        Customer customer = service.createCustomer(
            "Zozo Roro", "zozo@example.com");
        
        service.createTicket(
            "Low priority", 
            "Minor issue",
            customer.getId(),
            TicketPriority.LOW
        );

        service.createTicket(
                "Critical priority",
                "Service unavailable",
                customer.getId(),
                TicketPriority.CRITICAL
        );

        List<Ticket> sorted = 
                service.getTicketsSortedByPriority();
        
        check(sorted.size() == 2,
                "Two tickets should exist");

        check(
                sorted.get(0).getPriority() == TicketPriority.CRITICAL,
                "Critical ticket should appear first"
        );
    }
    
    private static void testMissingTicket() {

        TicketService service = newService();

        boolean thrown = false;

        try {
            service.getTicketOrThrow(999);
        } catch (TicketNotFoundException exception) {
            thrown = true;
        }

        check(thrown, "Missing ticket should thrown an exception");
    }

    private static void testClosedTicketCannotReopen() {

        TicketService service = newService();

        Customer customer = service.createCustomer(
                 "Zozo Roro",
                 "zozo@example.com"
        );

        Ticket ticket = service.createTicket(
                "Cannot login",
                "Authentication fails",
                customer.getId()
        );

        service.changeTicketStatus(
                ticket.getId(),
                TicketStatus.CLOSED
        );

        boolean rejected = false;

        try {
            service.changeTicketStatus(
                    ticket.getId(),
                    TicketStatus.OPEN
            );
        } catch (InvalidTicketStateException exception) {
            rejected = true;
        }

        check(rejected, "Closed ticket must not reopen");

        check(ticket.getStatus() == TicketStatus.CLOSED,
                "Rejected update must preserve CLOSED status");
    }

    private static void check(boolean condition, String message) {

        if (!condition) {
            throw new AssertionError(message);
        }
    }

}