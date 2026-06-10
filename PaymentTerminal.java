import java.util.Scanner;

public class PaymentTerminal {

    private static final Scanner sc = new Scanner(System.in);

    public static boolean pay(String method, double amount) {

        try {

            System.out.println("\n===== PAYMENT GATEWAY =====");
            System.out.println("Total Amount: " + amount + " TK");

            // ================= CASH =================
            if (method.equalsIgnoreCase("Cash")) {
                System.out.println("Please pay at counter: " + amount + " TK");
                System.out.println("Payment Successful ✔");
                return true;
            }

            // ================= BKASH =================
            if (method.equalsIgnoreCase("Bkash")) {

                System.out.print("Bkash Number (11 digit): ");
                String num = sc.nextLine();

                if (!num.matches("\\d{11}")) {
                    System.out.println("Invalid Bkash Number!");
                    return false;
                }

                System.out.println("Processing payment...");
                System.out.println("Deducting: " + amount + " TK");

                System.out.print("Bkash PIN (4 digit): ");
                String pin = sc.nextLine();

                if (!pin.matches("\\d{4}")) {
                    System.out.println("Invalid PIN format!");
                    return false;
                }

                System.out.println("Payment Successful ✔");
                return true;
            }

            // ================= NAGAD =================
            if (method.equalsIgnoreCase("Nagad")) {

                System.out.print("Nagad Number (11 digit): ");
                String num = sc.nextLine();

                if (!num.matches("\\d{11}")) {
                    System.out.println("Invalid Nagad Number!");
                    return false;
                }

                System.out.println("Processing payment...");
                System.out.println("Deducting: " + amount + " TK");

                System.out.print("Nagad PIN (4 digit): ");
                String pin = sc.nextLine();

                if (!pin.matches("\\d{4}")) {
                    System.out.println("Invalid PIN!");
                    return false;
                }

                System.out.println("Payment Successful ✔");
                return true;
            }

            // ================= CARD =================
            if (method.equalsIgnoreCase("Card")) {

                System.out.print("Card Number (16 digit): ");
                String card = sc.nextLine();

                if (!card.matches("\\d{16}")) {
                    System.out.println("Invalid Card Number!");
                    return false;
                }

                System.out.print("CVV (3 digit): ");
                String cvv = sc.nextLine();

                System.out.print("OTP (6 digit): ");
                String otp = sc.nextLine();

                if (cvv.matches("\\d{3}") && otp.matches("\\d{6}")) {
                    System.out.println("Payment Successful ✔");
                    return true;
                }

                System.out.println("Payment Failed!");
                return false;
            }

            System.out.println("Unknown Payment Method!");
            return false;

        } catch (Exception e) {
            System.out.println("Payment Error!");
            return false;
        }
    }
}