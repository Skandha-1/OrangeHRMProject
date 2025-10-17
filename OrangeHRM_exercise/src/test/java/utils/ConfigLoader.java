package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {
    private Properties properties;

    public ConfigLoader() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream("C://Users//DELL//eclipse-workspace//OrangeHRM_exercise//src//test//resources//config.properties")) {
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties file.");
        }
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}

