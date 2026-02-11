package com.tiatech.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ConfigurationPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators (Firefox-safe)
    private final By threeLineMenu =
            By.xpath("//div[@class='_menuTrigger_fbrkl_39']");

    private final By configuration =
            By.xpath("//div[normalize-space()='Configuration']");

    private final By referringProviderLink =
            By.xpath("//a[normalize-space()='Referring Provider Management']");

    private final By pageHeader =
            By.xpath("//h2[@class='page-title']");

    public ConfigurationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void openConfigurationPage() {

        WebElement menu = wait.until(
                ExpectedConditions.presenceOfElementLocated(threeLineMenu)
        );
        wait.until(ExpectedConditions.visibilityOf(menu));

        // Firefox-safe click
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", menu);

        WebElement config = wait.until(
                ExpectedConditions.elementToBeClickable(configuration)
        );
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", config);

        WebElement referring = wait.until(
                ExpectedConditions.elementToBeClickable(referringProviderLink)
        );
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", referring);
    }

    public void verifyConfigurationPage() {

        WebElement header = wait.until(
                ExpectedConditions.visibilityOfElementLocated(pageHeader)
        );

        String actualHeader = header.getText().trim();

        if (!actualHeader.equals("Referring Provider Management")) {
            throw new AssertionError(
                    "Expected: Referring Provider Management but found: " + actualHeader
            );
        }
    }
}
