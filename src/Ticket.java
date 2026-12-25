/*
 * Ticket represents a support request.
 *
 * Every ticket belongs to a Customer.
 */
public class Ticket {

    // Unique within our running application, but not globally unique.
    private final int id;

    // Short description of the issue.
    private final String title;

    // More detailed description of the issue.
    private final String description;

    /*
     *References to the Customer who created this ticket.
     * This is a bidirectional relationship, so the Customer class has a reference to its tickets       
    */
    private final Customer customer;
    /*
     * Creates a new ticket with the specified ID, title, and description.
     */
    public Ticket(int id, String title, String description, Customer customer) {
            
        // Validate the ticket ID is positive.
        if (id <= 0) {
            throw new IllegalArgumentException("Ticket ID must be positive.");
        }

        // A ticket must have a non-empty title.
        if (title == null || title.isBlank()){
            throw new IllegalArgumentException("Ticket title cannot be null or empty.");
        }

        // A ticket must have a non-empty description.
        if (description == null || description.isBlank()){
            throw new IllegalArgumentException("Ticket description cannot be null or empty.");
        }

        // Everyticket must belong to an existing Customer object, but we don't enforce that here. That will be handled in the Customer class. 
        if (customer == null) {
            throw new IllegalArgumentException("Ticket must belong to an existing Customer.");
        }

        // Initialize the ticket's fields.
        this.id = id;
        this.title = title.trim();
        this.description = description.trim();
        this.customer = customer;
    }

    // Getters for the ticket's fields.
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    // Getter to retrieve the Customer associated with this ticket.
    public Customer getCustomer() {
        return customer;
    }

    // Converts the ticket to a string representation for easy printing.
    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", customer=" + customer.getName() +
                '}';
            }


}