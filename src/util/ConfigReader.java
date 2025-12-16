package util;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties props = new Properties();

    static {
        try (FileInputStream fis = new FileInputStream("policies.cfg")) {
            props.load(fis);
        } catch (Exception e) {
            System.out.println("Could not load policies.cfg, using defaults.");
        }
    }

    public static int getMinLength() {
        return Integer.parseInt(props.getProperty("MIN_LENGTH", "8"));
    }

    public static boolean requireUppercase() {
        return Boolean.parseBoolean(props.getProperty("REQUIRE_UPPERCASE", "true"));
    }

    public static boolean requireDigit() {
        return Boolean.parseBoolean(props.getProperty("REQUIRE_DIGIT", "true"));
    }

    public static boolean requireSymbol() {
        return Boolean.parseBoolean(props.getProperty("REQUIRE_SYMBOL", "true"));
    }

    public static String getExportPath() {
        return props.getProperty("EXPORT_PATH", "export.csv");
    }
}
