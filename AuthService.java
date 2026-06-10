import java.io.*;

public class AuthService {

    private static final String FILE = "users.txt";

    public static void register(User u) throws Exception {

        BufferedReader br = FileUtil.read(FILE);
        String line;

        while ((line = br.readLine()) != null) {

            String[] arr = line.split(",");

            if (arr.length >= 2 && arr[0].equals(u.getUsername())) {
                br.close();
                throw new CustomException("User already exists!");
            }
        }

        br.close();

        FileUtil.write(FILE,
                u.getUsername() + "," + u.getPasswordHash()
        );
    }

    public static boolean login(String user, String pass) throws Exception {

        BufferedReader br = FileUtil.read(FILE);
        String line;

        String hash = String.valueOf(pass.hashCode());

        while ((line = br.readLine()) != null) {

            String[] arr = line.split(",");

            if (arr.length >= 2 &&
                    arr[0].equals(user) &&
                    arr[1].equals(hash)) {

                br.close();
                return true;
            }
        }

        br.close();
        return false;
    }
}