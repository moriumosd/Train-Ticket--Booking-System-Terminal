import java.io.*;

public class FileUtil {

    public static void write(String file, String data) throws Exception {
        FileWriter fw = new FileWriter(file, true);
        fw.write(data + "\n");
        fw.close();
    }

    public static BufferedReader read(String file) throws Exception {

        File f = new File(file);

        if (!f.exists()) {
            f.createNewFile();
        }

        return new BufferedReader(new FileReader(f));
    }
}