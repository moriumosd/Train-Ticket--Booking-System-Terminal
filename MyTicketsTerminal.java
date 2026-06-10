import java.io.*;

public class MyTicketsTerminal {

    private String user;

    public MyTicketsTerminal(String user) {
        this.user = user;
    }

    public void showTickets() {

        try {

            System.out.println("\n===== MY TICKETS =====");

            BufferedReader br = FileUtil.read("booking.txt");

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {

                String[] d = line.split(",");

                if (d.length >= 9 && d[1].equals(user)) {

                    found = true;

                    System.out.println(
                            "PNR: " + d[0] +
                            "\nRoute: " + d[2] + " -> " + d[3] +
                            "\nClass: " + d[4] +
                            "\nSeats: " + d[6] +
                            "\nTotal: " + d[7] +
                            "\nPayment: " + d[8] +
                            "\n-------------------"
                    );
                }
            }

            br.close();

            if (!found) {
                System.out.println("No tickets found!");
            }

        } catch (Exception e) {
            System.out.println("Error loading tickets!");
        }
    }
}