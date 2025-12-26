package org.insider.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigManager {

    private static final Properties CONFIG_FILE;

    static {
        String path = System.getProperty("user.dir") + "/configurations.properties";
        try (FileInputStream input = new FileInputStream(path)) {
            CONFIG_FILE = new Properties();
            CONFIG_FILE.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load properties file: " + path, e);
        }
    }

    public static String getProperty(String keyName) {
        return CONFIG_FILE.getProperty(keyName);
    }

}
