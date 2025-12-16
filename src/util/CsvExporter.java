package util;

import cipher.Cipher;
import vault.dat.PasswordEntry;

import java.io.FileWriter;
import java.util.Map;

public class CsvExporter {

    public static void export(Map<String, PasswordEntry> data, Cipher cipher) {

        String path = ConfigReader.getExportPath();

        try (FileWriter fw = new FileWriter(path)) {

            fw.write("Service,Username,Password\n");

            for (PasswordEntry entry : data.values()) {
                String decrypted = cipher.decrypt(entry.getPassword());

                fw.write(entry.getService() + ","
                        + entry.getUsername() + ","
                        + decrypted + "\n");
            }

            AuditLogger.log("Passwords exported to CSV");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
