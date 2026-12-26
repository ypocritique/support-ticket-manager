import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/*
 * TicketService coordinates business operations.
 *
 * It depends on TicketRepository, not HashMap.
 */
public class TicketService {

    // Customer remain in memory for this milestone.
    private final List<Customer> customers = new ArrayList<>();

    /*
     * The service knows the repository interface.
     * It does not know which implementation is used.
     */
    private final TicketRepository ticketRepository;

    // Simple ID generators for our in-memory application.
    private int nextCustomerId = 1;
    private int nextTicketId = 1;

    /*
     * Constructor injection.
     *
     *  The repository is supplied when the service is created.
     */
    public TicketService(TicketRepository ticketRepository) {

        if (ticketRepository == null) {
            throw new IllegalArgumentException(
                "Ticket repository is required."
            );
        }

        this.ticketRepository = ticketRepository;
    }

    /*
     *Create a customer 
     *
     * The constructor validates the customer's data
     * If validation fails, no customer is stored. 
    */
   public Customer createCustomer(String name, String email) {
       // Validation logic would go here
       Customer customer = new Customer(
            nextCustomerId, 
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
   *  Returns null if no customer matches.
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
   * and save it through the repository.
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

            // The service delegates storage. It does not call HashMap.put().
            ticketRepository.save(ticket);

            nextTicketId++;

            return ticket;
        }

        /*
         * Retrieve tickets through ther repository.
        */
        public List<Ticket> getTickets() {

            List<Ticket> result = ticketRepository.findAll();

            // HashMap does not guarantee ordering.
            result.sort(
                    (first, second) -> 
                            Integer.compare(first.getId(), second.getId())
            );
            return result;
        }

        /*
         * Find a ticket by its ID.
        */
        public Optional<Ticket> findTicketById(int id) {
            return ticketRepository.findById(id);
        }
}
