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

                case "5": filterTicketsByStatus();
                break;

                case "6": sortTicketsByPriority();
                break;

                case "7": changeTicketStatus();
                break;

                case "8": running = false;
                System.out.println("Goodbye!");
                break;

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
        System.out.println("5 - Filter tickets by status");
        System.out.println("6 - Sort tickets by priority");
        System.out.println("7 - Change ticket status");
        System.out.println("8 - Exit");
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
    * Reads ticket information from the console.
    *
    * Delegates ticket creation to TicketService.
    */
    private void addTicket() {
    
        // Step 1: Read the customer ID.
        System.out.print("Customer ID: ");
        String customerInput = scanner.nextLine();
    
        int customerId;
    
        try {
            // Convert the entered text to an integer.
            customerId = Integer.parseInt(customerInput.trim());
    
        } catch (NumberFormatException exception) {
    
            System.out.println("Customer ID must be a number.");
            return;
        }
    
        // Step 2: Read the ticket title.
        System.out.print("Ticket title: ");
        String title = scanner.nextLine();
    
        // Step 3: Read the ticket description.
        System.out.print("Ticket description: ");
        String description = scanner.nextLine();
    
        // Step 4: Read the priority.
        System.out.print(
            "Priority (LOW, MEDIUM, HIGH, CRITICAL): "
        );
    
        String priorityInput = scanner.nextLine();
    
        try {
    
            // Convert the entered text to a TicketPriority enum.
            TicketPriority priority = TicketPriority.valueOf(
                priorityInput.trim().toUpperCase(java.util.Locale.ROOT)
            );
    
            // Step 5: Delegate ticket creation to the service.
            Ticket ticket = service.createTicket(
                title,
                description,
                customerId,
                priority
            );
    
            // Step 6: Display the result.
            System.out.println(
                "Ticket created with ID: " + ticket.getId()
            );
    
        } catch (IllegalArgumentException exception) {
    
            System.out.println(
                "Error: " + exception.getMessage()
            );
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

   /*
    * Read a status from the user and display the matching tickets.
   */
    private void filterTicketsByStatus() {

            System.out.print(
                "Enter status (OPEN, IN_PROGRESS, RESOLVED, CLOSED): "
            );

            String input = scanner.nextLine();

            try {
                // Convert text into an enum constant.
                TicketStatus status = TicketStatus.valueOf(
                        input.trim().toUpperCase(java.util.Locale.ROOT)
                );

                List<Ticket> matchingTickets = 
                        service.findTicketsByStatus(status);
                
                if (matchingTickets.isEmpty()) {
                    System.out.println("No matching tickets.");
                    return;
                }

                for (Ticket ticket : matchingTickets) {
                    System.out.println();
                    System.out.println(ticket);
                }
            } catch (IllegalArgumentException exception) {

                System.out.println("Invalid status.");
            }
   }

    /*
    * Display tickets from highest to lowest priority.
    */
    private void sortTicketsByPriority() {
    
        List<Ticket> sortedTickets =
                service.getTicketsSortedByPriority();
    
        if (sortedTickets.isEmpty()) {
            System.out.println("No tickets found.");
            return;
        }
    
        for (Ticket ticket : sortedTickets) {
            System.out.println();
            System.out.println(ticket);
        }
    }

    /*
    * Ask the user to change an existing ticket's status.
    */
    private void changeTicketStatus() {
    
        try {
    
            System.out.print("Ticket ID: ");
    
            int ticketId = Integer.parseInt(
                    scanner.nextLine().trim()
            );
    
            System.out.print(
                    "New status (OPEN, IN_PROGRESS, RESOLVED, CLOSED): "
            );
    
            String input = scanner.nextLine();
    
            TicketStatus newStatus = TicketStatus.valueOf(
                    input.trim().toUpperCase(java.util.Locale.ROOT)
            );
    
            Ticket updated = service.changeTicketStatus(
                    ticketId,
                    newStatus
            );
    
            System.out.println(
                    "Ticket #" + updated.getId()
                            + " status changed to "
                            + updated.getStatus()
            );
    
        } catch (TicketNotFoundException
                | InvalidTicketStateException exception) {
    
            System.out.println("Error: " + exception.getMessage());
    
        } catch (IllegalArgumentException exception) {
    
            System.out.println("Invalid input: " + exception.getMessage());
        }
    }
}
