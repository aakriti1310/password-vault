package util;

import java.io.FileWriter;
import java.time.LocalDateTime;

public class AuditLogger {

    public static void log(String msg) {
        try (FileWriter fw = new FileWriter("audit_log.txt", true)) {
            fw.write(LocalDateTime.now() + " : " + msg + "\n");
        } catch (Exception ignored) {}
    }
}
