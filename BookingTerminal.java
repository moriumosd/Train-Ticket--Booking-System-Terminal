import java.util.*;

public class BookingTerminal {

    private String user;
    private Scanner sc = new Scanner(System.in);

    private List<String> selectedSeats = new ArrayList<>();

    public BookingTerminal(String user) {
        this.user = user;
    }

    public void book() {

        try {

            System.out.println("\n===== BOOK TICKET =====");

            System.out.print("From: ");
            String from = sc.nextLine();

            System.out.print("To: ");
            String to = sc.nextLine();

            System.out.print("Class (Shovon/Snigdha/AC Seat/AC Berth): ");
            String type = sc.nextLine();

            System.out.print("Payment Method (Cash/Bkash/Nagad/Card): ");
            String method = sc.nextLine();

            System.out.print("Seat numbers (S1,S2,S3,...): ");
            String seatInput = sc.nextLine();

            String[] seats = seatInput.split(",");
            selectedSeats.clear();

            for (String s : seats) {
                if (!s.trim().isEmpty()) {
                    selectedSeats.add(s.trim().toUpperCase());
                }
            }

            int qty = selectedSeats.size();

            double routePrice = getRoutePrice(from, to);
            double classPrice = getClassPrice(type);

            double total = (routePrice + classPrice) * qty;

            // ❗❗ PAYMENT FIX HERE (YOUR REQUEST PART)
            if (!PaymentTerminal.pay(method, total)) {
                System.out.println("Payment Failed!");
                return;
            }

            String pnr = "PNR" + System.currentTimeMillis();
            String seatStr = String.join(",", selectedSeats);

            String data =
                    pnr + "," + user + "," +
                    from + "," + to + "," +
                    type + "," + qty + "," +
                    seatStr + "," +
                    total + "," + method;

            FileUtil.write("booking.txt", data);

            System.out.println("\n✔ BOOKING SUCCESSFUL");
            System.out.println("PNR: " + pnr);
            System.out.println("TOTAL: " + total);

        } catch (Exception e) {
            System.out.println("Booking Error!");
        }
    }

    private double getRoutePrice(String from, String to) {

        if (from.equalsIgnoreCase("Dhaka") && to.equalsIgnoreCase("Chattogram")) return 850;
        if (from.equalsIgnoreCase("Dhaka") && to.equalsIgnoreCase("Sylhet")) return 700;
        if (from.equalsIgnoreCase("Dhaka") && to.equalsIgnoreCase("Khulna")) return 750;
        if (from.equalsIgnoreCase("Dhaka") && to.equalsIgnoreCase("Rajshahi")) return 650;
        if (from.equalsIgnoreCase("Chattogram") && to.equalsIgnoreCase("Cox's Bazar")) return 500;

        return 600;
    }

    private double getClassPrice(String type) {

        if (type.equalsIgnoreCase("Snigdha")) return 250;
        if (type.equalsIgnoreCase("AC Seat")) return 500;
        if (type.equalsIgnoreCase("AC Berth")) return 800;

        return 0;
    }
}