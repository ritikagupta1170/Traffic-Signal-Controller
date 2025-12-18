package smarttraffic.utils;

import java.io.FileWriter;
import java.io.IOException;

public class FileLogger {

    public static void log(String data) {
        try {
            FileWriter fw = new FileWriter("traffic_log.txt", true);
            fw.write(data + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error writing log file.");
        }
    }
}
