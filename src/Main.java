import java.util.ArrayList;
import java.util.Scanner;

/*
 * Day 1 Support Ticket Manager
 *
 * Concepts:
 * - printing
 * - input
 * - strings
 * - methods
 * - loops
 * - lists
 */
public class Main {

    /*
     * Stores ticket titles.
     *
     * Example:
     * "Cannot login"
     * "Password reset request"
     */
    static ArrayList<String> tickets = new ArrayList<>();

    public static void main(String[] args) {

        /*
         * Reads keyboard input.
         */
        Scanner scanner = new Scanner(System.in);

        /*
         * Program keeps running until user exits.
         */
        while (true) {

            printMenu();

            String choice = scanner.nextLine();

            if (choice.equals("1")) {

                addTicket(scanner);

            } else if (choice.equals("2")) {

                listTickets();

            } else if (choice.equals("3")) {

                System.out.println("Goodbye");
                break;

            } else {

                System.out.println("Invalid option");
            }
        }
    }

    /*
     * Displays menu.
     */
    public static void printMenu() {

        System.out.println();
        System.out.println("SUPPORT TICKET MANAGER");
        System.out.println("1 - Add ticket");
        System.out.println("2 - List tickets");
        System.out.println("3 - Exit");
    }

    /*
     * Adds a new ticket to the list.
     */
    public static void addTicket(Scanner scanner) {

        System.out.println("Enter ticket title:");

        String title = scanner.nextLine();

        tickets.add(title);

        System.out.println("Ticket saved.");
    }

    /*
     * Displays all tickets.
     */
    public static void listTickets() {

        if (tickets.isEmpty()) {

            System.out.println("No tickets found.");
            return;
        }

        System.out.println("Current tickets:");

        for (String ticket : tickets) {

            System.out.println("- " + ticket);
        }
    }
}
