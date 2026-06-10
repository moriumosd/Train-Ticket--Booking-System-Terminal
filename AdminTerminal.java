import java.io.*;

public class AdminTerminal {

    public void showAllBookings() {

        try {

            System.out.println("\n===== ADMIN PANEL =====");

            BufferedReader br = FileUtil.read("booking.txt");

            String line;
            int count = 0;
            double revenue = 0;

            while ((line = br.readLine()) != null) {

                String[] d = line.split(",");

                if (d.length >= 9) {

                    count++;

                    System.out.println(
                            "PNR: " + d[0] +
                            "\nUser: " + d[1] +
                            "\nRoute: " + d[2] + " -> " + d[3] +
                            "\nClass: " + d[4] +
                            "\nSeats: " + d[5] +
                            "\nTotal: " + d[7] +
                            "\n-------------------"
                    );

                    try {
                        revenue += Double.parseDouble(d[7]);
                    } catch (Exception ignored) {}
                }
            }

            br.close();

            System.out.println("\nTOTAL BOOKINGS: " + count);
            System.out.println("TOTAL REVENUE: " + revenue);

        } catch (Exception e) {
            System.out.println("Admin Error!");
        }
    }
}