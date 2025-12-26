package org.insider.utils;

import lombok.extern.log4j.Log4j2;

@Log4j2
public class BrowserUtils{

    public static void navigateTo(String urlKey) {
        log.info("Navigating to: {}", urlKey);
        DriverManager.getWebDriver().get(ConfigManager.getProperty(urlKey));
    }

    public static String getCurrentUrl() {
        log.info("Getting current URL");
        return DriverManager.getWebDriver().getCurrentUrl();
    }

    public static boolean urlContains(String text) {
        log.info("Checking if URL contains: {}", text);
        try {
            return getCurrentUrl().contains(text);
        } catch (NullPointerException e) {
            throw new RuntimeException("URL could not be retrieved", e);
        }
    }

}
