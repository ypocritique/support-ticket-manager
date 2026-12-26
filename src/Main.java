import java.util.Scanner;

/*
 * Main is the composition root.
 *
 * It creates objects and connects their dependencies.
*/
public class Main {

    public static void main(String[] args) {

        // Create the concrete storage implementation.
        TicketRepository repository = new InMemoryTicketRepository();

        // Inject the repository into the service.
        TicketService service = new TicketService(repository);

        // Create a Scanner connected to keyboard input.
        Scanner scanner = new Scanner(System.in);

        // Give the UI refernces to its dependencies.
        ConsoleUI ui = new ConsoleUI(service, scanner);

        // Start the interactive application.
        ui.start();

        // Close the scanner when finished.
        scanner.close();
    }
}