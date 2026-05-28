package config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigHelper {

    private ConfigHelper() {}

    public static String getBaseUrlV2() {
        return getProperty("url.v2");
    }

    public static String getBaseUrlV3() {
        return getProperty("url.v3");
    }

    private static String getProperty(String key) {
        try (InputStream is = ConfigHelper.class
                .getClassLoader()
                .getResourceAsStream("application.properties")) {

            if (is == null) {
                throw new RuntimeException("application.properties not found on classpath");
            }

            Properties props = new Properties();
            props.load(is);

            String value = props.getProperty(key);
            if (value == null) {
                throw new RuntimeException("Missing property: " + key);
            }

            return value;

        } catch (Exception e) {
            throw new RuntimeException("Cannot read property: " + key, e);
        }
    }
}