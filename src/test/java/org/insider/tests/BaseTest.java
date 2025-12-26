package org.insider.tests;

import lombok.extern.log4j.Log4j2;
import org.insider.utils.ConfigManager;
import org.insider.utils.DriverManager;
import org.insider.utils.Pages;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

@Log4j2
public class BaseTest {

    protected Pages pages;

    @BeforeClass
    public void setUp() {
        log.info("---------------Test Automation has started------------");
        log.info("Browser: {}", ConfigManager.getProperty("browser"));
        pages = new Pages();
    }

    @AfterClass
    public void tearDown() {
        log.info("---------------Test Automation has ended------------");
        DriverManager.closeDriver();
    }

}
