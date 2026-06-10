import java.util.Scanner;

public class DashboardTerminal {

    private String user;
    Scanner sc = new Scanner(System.in);

    public DashboardTerminal(String user) {
        this.user = user;
    }

    public void start() {

        while (true) {

            System.out.println("\n===== DASHBOARD =====");
            System.out.println("Logged in as: " + user);

            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. My Tickets");
            System.out.println("4. Admin Panel");
            System.out.println("5. Logout");

            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    new BookingTerminal(user).book();
                    break;

                case 2:
                    new CancelTerminal(user).cancelTicket();
                    break;

                case 3:
                    new MyTicketsTerminal(user).showTickets();
                    break;

                case 4:
                    new AdminTerminal().showAllBookings();
                    break;

                case 5:
                    System.out.println("Logged Out!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}