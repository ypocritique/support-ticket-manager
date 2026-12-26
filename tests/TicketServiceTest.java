



/*
 * Automated tests for TicketService.
 *
 * These tests do not require:
 * -Scanner
 * -ConsolUI
 * -keyboard input
 * -PostgreSQL
*/
public class TicketServiceTest {

    public static void main(String[] args) {

        testCustomerCreation();
        testTicketCreation();
        testInvalidCustomer();
        testInvalidTitle();
        testListProtection();

        System.out.println("All tests passed!");
    }

    /*
     * Test 1: Creating a customer stores it.
    */
   private static void testCustomerCreation() {

        TicketService service = new TicketService(new InMemoryTicketRepository());

        Customer customer = service.createCustomer(
            "Zozo Roro",
            "zozo@example.com"
        );
        check(customer.getId() == 1, "Customer ID should be 1");
        check(service.getCustomers().size() == 1,
                "Customer should be stored");
   }

       /*
     * Test 2: A ticket refers to the correct customer.
     */
    private static void testTicketCreation() {

        TicketService service = new TicketService(new InMemoryTicketRepository());

        Customer customer = service.createCustomer(
                "Alice Martin",
                "alice@example.com"
        );

        Ticket ticket = service.createTicket(
                "Cannot login",
                "Password rejected",
                customer.getId()
        );

        check(ticket.getId() == 1, "Ticket ID should be 1");
        check(ticket.getCustomer() == customer,
                "Ticket should reference the existing customer");
        check(service.getTickets().size() == 1,
                "Ticket should be stored");
    }

   /*
    * Test 3: Reject nonexistent customers.
   */
  private static void testInvalidCustomer() {

    TicketService service = new TicketService(new InMemoryTicketRepository());

    boolean rejected = false;

    try {
        service.createTicket(
            "Cannot login",
            "Password rejected",
            999 
        );
    } catch (IllegalArgumentException exception) {
        rejected = true;
    }
    check(rejected, "Unknown customer should be rejected");
    check(service.getTickets().isEmpty(),
            "Invalid ticket must not be stored");
  }

  /*
   * Test 4: Reject blank ticket titles.
  */
  private static void testInvalidTitle() {

    TicketService service = new TicketService(new InMemoryTicketRepository());

    Customer customer = service.createCustomer(
        "Zozo Roro",
        "zozo@example.com"
    );

    boolean rejected = false;

    try {
        service.createTicket(
            "  ",
            "Password rejected",
            customer.getId()
        );
    } catch (IllegalArgumentException exception) {
        rejected = true;
    }
    check(rejected, "Blank title should be rejected");
    check(service.getTickets().isEmpty(),
                "Invalid ticket must not be stored");
  }


    /*
     * Test 5: External callers cannot clear internal storage.
     */
    private static void testListProtection() {

        TicketService service = new TicketService(new InMemoryTicketRepository());

        service.createCustomer(
                "Alice Martin",
                "alice@example.com"
        );

        // Clear the returned copy.
        service.getCustomers().clear();

        // Internal storage must remain unchanged.
        check(service.getCustomers().size() == 1,
                "Internal customer list must remain protected");
    }

    /*
     * Small assertion helper.
     *
     * A failed condition stops the test program.
     */
    private static void check(boolean condition, String message) {

        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
