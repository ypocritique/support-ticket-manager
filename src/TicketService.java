import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
// import java.util.Optional;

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
    * Create a ticket with the default MEDIUM priority.
    * 
    * Preserves compatibility with Day 4 callers.
    */
    public Ticket createTicket(
            String title,
            String description,
            int customerId) {
        
        return createTicket(
            title, 
            description, 
            customerId, 
            TicketPriority.MEDIUM
        );
    }


    /*
    * Create a ticket with an explicitly selected priority.
    * 
    */
    public Ticket createTicket(
            String title,
            String description,
            int customerId,
            TicketPriority priority) {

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
                    customer,
                    priority
                );

                // The service delegates storage. It does not call HashMap.put().
                ticketRepository.save(ticket);

                nextTicketId++;

                return ticket;
            }

    /*
    * Return all tickets ordered by their IDs.
    *
    * The repository handles retrieval.
    * The service handles ordering.
    */
    public List<Ticket> getTickets() {

        // Retrieve tickets from the repository.
        List<Ticket> tickets = ticketRepository.findAll();

        // Sort by ticket ID in ascending order.
        tickets.sort(
            (first, second) ->
                Integer.compare(first.getId(), second.getId())
        );

        return tickets;
    }

    /*
    * Return only tickets with the requested status.
    */
    public List<Ticket> findTicketsByStatus(TicketStatus status) {

        if (status == null) {
            throw new IllegalArgumentException(
                "Status  is required."
            );
        }

        return  ticketRepository.findAll()
                    .stream()
                    .filter(ticket -> ticket.getStatus() == status)
                    .sorted(
                            Comparator.comparing(Ticket::getId)
                        )
                    .toList();
    }

    /*
        * Return tickets ordered by priority.
        *
        * CRITICAL first, LOW last.
    */
    public List<Ticket> getTicketsSortedByPriority() {

        return ticketRepository.findAll()
                .stream()
                .sorted(
                    Comparator.comparingInt(
                        (Ticket ticket) -> 
                                ticket.getPriority().getRank()
                        )
                .reversed()
                .thenComparingInt(Ticket::getId)
                )
                .toList();

    }   

    /*
        * Retrieve a ticket or signal that it does not exist.
    */
    public Ticket getTicketOrThrow(int ticketId) {

        return ticketRepository.findById(ticketId)
                .orElseThrow(
                    () -> new TicketNotFoundException(ticketId)
                );
    }

    /*
        * Change the status of an existing ticket.
    */
    public Ticket changeTicketStatus(
            int ticketId,
            TicketStatus newStatus) {

        // Retrieve the ticket or throw an exception if it does not exist.
        Ticket ticket = getTicketOrThrow(ticketId);
         
        // Apply the domain rule.
        ticket.changesStatus(newStatus);

        // Delegate storage to the repository.
        ticketRepository.save(ticket);

        return ticket;
    }
}
