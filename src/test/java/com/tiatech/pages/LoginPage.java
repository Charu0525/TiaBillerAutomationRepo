package com.tiatech.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    // Locators
    By username = By.xpath("//input[@name='username']");
    By password = By.xpath("//input[@name='password']");
    By loginBtn = By.xpath("//button[.//text()[contains(.,'Login')]]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login(String usernameInput, String passwordInput) {

        try {
            // Wait for page to load
            Thread.sleep(2000);

            // Enter username
            WebElement usernameField = driver.findElement(username);
            usernameField.sendKeys(usernameInput);

            Thread.sleep(1000);

            // Enter password
            WebElement passwordField = driver.findElement(password);
            passwordField.sendKeys(passwordInput);

            Thread.sleep(1000);

            // Click Login using JS
            WebElement loginButton = driver.findElement(loginBtn);
            clickUsingJS(loginButton);

            Thread.sleep(2000);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // JS Click method
    private void clickUsingJS(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        js.executeScript("arguments[0].click();", element);
    }
}
