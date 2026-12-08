package shms;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SystemLogger {
    private static final SystemLogger INSTANCE = new SystemLogger();
    private static final DateTimeFormatter FORMAT =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private SystemLogger() { }

    public static SystemLogger getInstance() { return INSTANCE; }

    public synchronized void log(String message) {
        System.out.println("[LOG " + LocalDateTime.now().format(FORMAT) + "] " + message);
    }
}
