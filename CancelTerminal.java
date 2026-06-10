import java.io.*;

public class CancelTerminal {

    private String user;

    public CancelTerminal(String user) {
        this.user = user;
    }

    public void cancelTicket() {

        try {

            java.util.Scanner sc = new java.util.Scanner(System.in);

            System.out.print("Enter PNR to cancel: ");
            String pnr = sc.nextLine();

            File inputFile = new File("booking.txt");
            File tempFile = new File("temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length >= 2
                        && data[0].equals(pnr)
                        && data[1].equals(user)) {
                    found = true;
                    continue;
                }

                bw.write(line);
                bw.newLine();
            }

            br.close();
            bw.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

            if (found) {
                System.out.println("Ticket Cancelled Successfully!");
            } else {
                System.out.println("PNR not found!");
            }

        } catch (Exception e) {
            System.out.println("Cancel Error!");
        }
    }
}