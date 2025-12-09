import java.io.FileWriter;
import java.io.IOException;

public class Log {
    private static Log instance;
    private StringBuilder logContent;

    private Log() {
        logContent = new StringBuilder();
    }

    public static Log getInstance() {
        if (instance == null) {
            instance = new Log();
        }
        return instance;
    }

    public void logEvent(String event) {
        logContent.append(event).append("\n");
    }

    public String getLogContent() {
        return logContent.toString();
    }

    public void saveLogToFile(String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(logContent.toString());
            System.out.println("Log has been saved to: " + filename);
        } catch (IOException e) {
            System.out.println("Error saving log to file: " + e.getMessage());
        }
    }
}
