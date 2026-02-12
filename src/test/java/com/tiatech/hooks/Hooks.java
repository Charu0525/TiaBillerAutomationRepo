package com.tiatech.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class Hooks {

    private static WebDriver driver;

    public static WebDriver getDriver() {
        return driver;
    }

    @Before
    public void setUp() {

        FirefoxOptions options = new FirefoxOptions();

        // Firefox-specific settings
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        driver = new FirefoxDriver(options);
        driver.manage().window().maximize(); // Firefox needs this explicitly
        driver.get("https://tiabilleruat.tiatech.net/login");
    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            byte[] screenshot =
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", scenario.getName());
        }

        if (driver != null) {
            driver.quit();
        }
    }

}
