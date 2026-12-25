/*
 * Customer represents someone who requests technical support.
 * Each Customer object has its own:
 * - id
 * - name
 * - email
 */
public class Customer {

    //Fields: the information stored in each Customer object.
    // private prevents other classes from directly changing them.
    // final means that each field can only be assigned once.
    private final int id;
    private final String name;
    private final String email;

    /*
     * Constructor
     * 
     * Called when we create a Customer using "new"
     *   
     * Parameters provide the values needed 
     * to initialize the new object.   
     */
    public Customer(int id, String name, String email) {
        // Reject invalid customer IDs.
        if (id <= 0) {
            throw new IllegalArgumentException("Customer ID must be positive.");
        }
        // Simple input validation, not full email verification.
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Customer email cannot be blank");
        }

        /*
         * "this.id" means the object's field.
         * id" means the constructor parameter.
         * Initialize the fields with the provided values.
         */
        this.id = id;
        this.name = name.trim();
        this.email = email.trim();
    }

    // Getters: methods that allow other classes to read the customer 's ID field.
    public int getId() {
        return id;
    }

    // Getters: methods that allow other classes to read the customer 's name field.
    public String getName() {
        return name;
    }

    // Getters: methods that allow other classes to read the customer 's email field.
    public String getEmail() {
        return email;
    }

    /*
     * Defines a readable text representation of a Customer object.
     */
    @Override
    public String toString() {
        return "Customer #" + id
                + " | " + name
                + " | " + email;
    }
}