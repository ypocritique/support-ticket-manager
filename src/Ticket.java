/*
 *
 * For a customer support request.
 * 
 * Ticket is responsible for maintaining 
 * its own valid state.
 */
public class Ticket {

    private final int id;
    private final String title;
    private final String description;
    private final Customer customer;

    // Priority is assigned when the ticket is created.
    private final TicketPriority priority;

    // Status changes throughout the ticket lifecycle.
    private /*final*/ TicketStatus status; // had to remove 'final' to assign a 'newStatus'.

    /*
     * Constructor used by our existing service.
     * 
     * Every ticket starts with the state "OPEN".
    */
    public Ticket(
            int id,
            String title,
            String description,
            Customer customer,
            TicketPriority priority) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Ticket ID must be positive."
                    );
                }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException(
                    "Ticket title cannot be blank."
            );
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException(
                    "Ticket description cannot be blank."
            );
        }

        if (customer == null) {
            throw new IllegalArgumentException(
                "A ticket must belong to a customer."
            );
        }

        if (priority == null) {
            throw new IllegalArgumentException(
                "Ticket priority is required."
            );
        }
        

        this.id = id;
        this.title = title;
        this.description = description;
        this.customer = customer;
        this.priority = priority;

        // New tickets always start in the OPEN state.
        this.status = TicketStatus.OPEN;
    }

    /*
     * Backward-compatible constructor.
     *
     * Existing Day 4 code can still create tickets
     * without explicitly providing a priority.
    */
    public Ticket(
            int id,
            String title,
            String description,
            Customer customer) {
        this(
                id,
                title,
                description,
                customer,
                TicketPriority.MEDIUM
            );

        }

        public int getId() {
            return id;
        }

        public  String getTitle() {
            return title;
        }

        public String getDescription() {
            return description;
        }

        public Customer getCustomer() {
            return customer;
        }

        public TicketPriority getPriority() {
            return priority;
        }

        public TicketStatus getStatus() {
            return status;
        }

        /* 
         * Change the ticket'status while enforcing business rules.
         *
         * This method owns the rule for valid transition.
         */
        public void changesStatus(TicketStatus newStatus) {

            if (newStatus == null) {
                throw new IllegalArgumentException(
                    "Ticket status cannot be null."
                );
            }

            // Closd tickets cannot be reopened in our Day 5 model.
            if (status == TicketStatus.CLOSED
                    && newStatus != TicketStatus.CLOSED) {

                throw new InvalidTicketStateException(
                    "Closed tickets cannot change status."
                );
            }

            this.status = newStatus;
        }

        @Override
        public String toString() {

            return "Ticket #" + id 
                    + "\nTitle: " + title
                    + "\nDescription: " + description
                    + "\nCustomer: " + customer.getName()
                    + "\nStatus: " + status
                    + "\nPriority: " + priority;
        }

}