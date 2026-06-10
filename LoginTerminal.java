import java.util.Scanner;

public class LoginTerminal {

    Scanner sc = new Scanner(System.in);

    public void start() {

        while (true) {

            System.out.println("\n===== TRAIN SYSTEM =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");

            System.out.print("Choose: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    login();
                    break;

                case 2:
                    register();
                    break;

                case 3:
                    System.exit(0);

                default:
                    System.out.println("Invalid!");
            }
        }
    }

    private void login() {

        try {

            System.out.print("Username: ");
            String user = sc.nextLine();

            System.out.print("Password: ");
            String pass = sc.nextLine();

            boolean ok = AuthService.login(user, pass);

            if (ok) {
                System.out.println("Login Success!");
                new DashboardTerminal(user).start();
            } else {
                System.out.println("Login Failed!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void register() {

        try {

            System.out.print("Username: ");
            String user = sc.nextLine();

            System.out.print("Password: ");
            String pass = sc.nextLine();

            AuthService.register(new User(user, pass));

            System.out.println("Registered Successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}