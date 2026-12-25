import java.util.Scanner;

/*
 * Main is the application's entry point.
 *
 * It's only responsibility is to assemble
 * the application components and start the UI.
*/
public class Main {

    public static void main(String[] args) {

        // Create the application service.
        TicketService service = new TicketService();

        // Create a Scanner connected to keyboard input.
        Scanner scanner = new Scanner(System.in);

        // Give the UI refernces to its dependencies.
        ConsoleUI ui = new ConsoleUI(service, scanner);

        // Start the interactive application.
        ui.start();
    }
}