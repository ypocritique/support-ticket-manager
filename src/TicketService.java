import java.util.ArrayList;
import java.util.List;

/*
 * TicketService provides methods for managing tickets.
 *
 * It does not read keyboard input, print menus or depend on Scanner.
 * 
 * It does create customers, create tickets, find customers and return stored objects.
 */
public class TicketService {

    // Private lists store references to domain objects.
    private final List<Customer> customers = new ArrayList<>();
    private final List<Ticket> tickets = new ArrayList<>();

    // Simple ID generators for our in-memory application.
    private int nextCustomerId = 1;
    private int nextTicketId = 1;

    /*
     *Create a customer 
     *
     * The constructor validates the customer's data
     * If validation fails, no customer is stored. 
    */
   public Customer createCustomer(String name, String email) {
       // Validation logic would go here
       Customer customer = new Customer(
            nextCustomerId++, 
            name, 
            email
        );
       customers.add(customer);
       nextCustomerId++;
       return customer;
   }

   /*
    * Return a defensive copy of the customer list.
    *
    * Callers cannot directly modify our internal list.
   */
  public List<Customer> getCustomers() {
    return new ArrayList<>(customers);
  }

  /*
   * Find a customer using their unique ID.
   *
   *  Returns null ifu no customer matches.
  */
  public Customer findCustomerById(int id) {

    for (Customer customer : customers) {
        if (customer.getId()  == id) {
            return customer;
        }
    }
    return null;
  }

  /*
   * Create a support ticket for an existing customer.
  */
  public Ticket createTicket(
        String title,
        String description,
        int customerId) {

            // Find the customer associated with the supplied ID.
            Customer customer = findCustomerById(customerId);

            // Enforce the rule.
            if (customer == null) {
                throw new IllegalArgumentException(
                    "Customer does not exist."
                );
            }

            // Ticket constructor validates title and description.
            Ticket ticket = new Ticket(
                nextTicketId, 
                title, 
                description, 
                customer
            );

            // Store the ticket only after successful construction.
            tickets.add(ticket);
            nextTicketId++;

            return ticket;
        }

        /*
         * Return a defensive copy of the ticket list.
        */
        public List<Ticket> getTickets() {
            return new ArrayList<>(tickets);
        }
}
