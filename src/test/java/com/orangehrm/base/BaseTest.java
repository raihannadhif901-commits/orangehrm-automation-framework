package com.orangehrm.base;

import com.orangehrm.driver.DriverFactory;
import com.orangehrm.utils.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;
    protected final Logger log = LogManager.getLogger(this.getClass());

    @BeforeMethod
    public void setUp() {
        String browser = ConfigReader.getProperty("browser");
        int timeout = Integer.parseInt(ConfigReader.getProperty("timeout"));
        String baseUrl = ConfigReader.getProperty("baseUrl");

        log.debug("Membuka browser: {}", browser);
        DriverFactory.initDriver(browser, timeout);
        driver = DriverFactory.getDriver();

        log.info("Navigasi ke URL: {}", baseUrl);
        driver.get(baseUrl);
    }

    @AfterMethod
    public void tearDown() {
        log.debug("Menutup browser");
        DriverFactory.quitDriver();
    }
}