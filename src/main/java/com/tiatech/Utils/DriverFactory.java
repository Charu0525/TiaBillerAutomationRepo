package com.tiatech.Utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final Properties PROPS = loadProperties();

    public static WebDriver getDriver() {
        if (DRIVER.get() == null) {
            initDriver();
        }
        return DRIVER.get();
    }

    public static void initDriver() {
        String browser = PROPS.getProperty("browser", "firefox").toLowerCase();

        switch (browser) {
            case "firefox":
            default:
                WebDriverManager.firefoxdriver().setup();

                FirefoxOptions options = new FirefoxOptions();

                // Headless mode
                if (Boolean.parseBoolean(PROPS.getProperty("headless", "false"))) {
                    options.addArguments("-headless");
                }

                // Extra Firefox arguments
                String extraArgs = PROPS.getProperty("firefox.args", "");
                if (extraArgs != null && !extraArgs.trim().isEmpty()) {
                    for (String arg : extraArgs.split(",")) {
                        String trimmed = arg.trim();
                        if (!trimmed.isEmpty()) {
                            options.addArguments(trimmed);
                        }
                    }
                }

                DRIVER.set(new FirefoxDriver(options));
                break;
        }

        // Timeouts & window settings
        long implicit = Long.parseLong(PROPS.getProperty("implicit-wait", "5"));
        DRIVER.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicit));

        long pageLoad = Long.parseLong(PROPS.getProperty("page-load-timeout", "30"));
        DRIVER.get().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoad));

        if (Boolean.parseBoolean(PROPS.getProperty("start-maximized", "true"))) {
            DRIVER.get().manage().window().maximize();
        }
    }

    public static void quitDriver() {
        if (DRIVER.get() != null) {
            DRIVER.get().quit();
            DRIVER.remove();
        }
    }

    private static Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream in = DriverFactory.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (in != null) {
                props.load(in);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
        return props;
    }
}
