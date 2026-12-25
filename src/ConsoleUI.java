import java.util.List;
import java.util.Scanner;

/*
 * ConsoleUI handles interaction with the user.
 *
 * It knows HOW to communicate with the user.
 * 
 * It delegates business operations to TicketService.
*/
public class ConsoleUI {

    // Reference to the aplication service 
    private final TicketService service;

    // Scanner reads keyboard input.
    private final Scanner scanner;

    /*
     * Constructor injection.
     *
     * The UI receives the service it depends on.
    */
   public ConsoleUI(TicketService service, Scanner scanner) {
    this.service = service;
    this.scanner = scanner;
   }

   /*
    * Main application loop.
    */
   public void start() {

    boolean running = true;

    while (running) {
        
        printMenu();
        
        String choice = scanner.nextLine();

        switch (choice) {

            case "1": addCustomer();
            break;

            case "2": listCustomers();
            break;

            case "3": addTicket();
            break;

            case "4": listTickets();
            break;

            case "5": running = false;
            System.out.println("Goodbye!");

            default: System.out.println("Invalid option.");

            }
        }

    }

    /*
     * Display the menu.
    */
    private void printMenu() {

        System.out.println();
        System.out.println("SUPPORT TICKET MANAGER");
        System.out.println("1 - Add customer");
        System.out.println("2 - List customers");
        System.out.println("3 - Add ticket");
        System.out.println("4 - List tickets");
        System.out.println("5 - Exit");
        System.out.print("Choose an option: ");
    }

    /*
     * Read customer information from the terminal.
    */
   private void addCustomer() {

    System.out.print("Customer name: ");
    String name = scanner.nextLine();

    System.out.print("Customer email: ");
    String email = scanner.nextLine();

    try {

        // Delegate customer creation to the service.
        Customer customer = service.createCustomer(name, email);

        System.out.println("Customer created with ID: " + customer.getId());    
        } catch (IllegalArgumentException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
   }

   /*
    * Display customers returned by the service.
   */
   private void listCustomers() {

    List<Customer> customers = service.getCustomers();

    if (customers.isEmpty()) {
        System.out.println("No customers found.");
        return;
        }

    for (Customer customer : customers) {
        System.out.println(customer);
        }

    }

    /*
     * Read ticket information.
     */
    private void addTicket() {

        System.out.print("Customer ID: ");
        String customerInput = scanner.nextLine();

        int customerId;

        try {
                customerId = Integer.parseInt(customerInput);

                } catch (NumberFormatException exception) {

                    System.out.println("Customer ID must be a number.");
                    return;
                }

                System.out.print("Ticket title: ");
                String title = scanner.nextLine();

                System.out.print("Ticket description: ");
                String description = scanner.nextLine();

                try {

                    // Delegate ticket creation to the service.
                    Ticket ticket = service.createTicket(title, description, customerId);

                    System.out.println("Ticket created with ID: " + ticket.getId());    
                } catch (IllegalArgumentException exception) {
                    System.out.println("Error: " + exception.getMessage()); 
                }

        }

    /*
     * Display tickets returned by the service.
    */
    private void listTickets() {
        List<Ticket> tickets = service.getTickets();

        if (tickets.isEmpty()) {
            System.out.println("No tickets found.");
            return;
        }

        for (Ticket ticket : tickets) {

            System.out.println();
            System.out.println(ticket);
        }

   }


}
