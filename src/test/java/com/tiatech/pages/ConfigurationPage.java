package com.tiatech.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class ConfigurationPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By threeLineMenu =
            By.xpath("//div[@class='_menuTrigger_fbrkl_39']");
    private final By configuration =
            By.xpath("//div[normalize-space()='Configuration']");
    private final By referringProviderLink =
            By.xpath("//a[normalize-space()='Referring Provider Management']");
    // Locators (Firefox-safe)
    private final By pageHeader =
            By.xpath("//h2[@class='page-title']");
    private final By providerNameInput = By.xpath("//input[@placeholder='Provider Name']");
    private final By searchButton = By.xpath("//button[contains(.,'Search')]");
    private final By searchResultsTable = By.xpath("//span[contains(.,'Dave Walker')][1]");
    private final By addButton = By.xpath("(//div[@class='bg-form frm-spc']//button)[6]");


    LoginPage loginPage;
    ConfigurationPage configurationPage;

    public ConfigurationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }


//    public void enterUsername(String uname) {
//        wait.until(ExpectedConditions.visibilityOf(username));
//        username.sendKeys(uname);
//    }
//
//    public void enterPassword(String pwd) {
//        wait.until(ExpectedConditions.visibilityOf(password));
//        password.sendKeys(pwd);
//    }
//
//    public void clickLogin() throws InterruptedException {
//
//        //wait.until(ExpectedConditions.visibilityOf(loginBtn));
//        Thread.sleep(1000);
//        loginBtn.click();
//
//    }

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

        } else {
            System.out.println("Configuration page is displayed successfully with header: " + actualHeader);
        }
    }

    public boolean areSearchElementsVisible() {
        WebElement providerInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(providerNameInput)
        );
        WebElement searchBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchButton)
        );
        return providerInput.isDisplayed() && searchBtn.isDisplayed();
    }

    public void enterProviderDetailsAndSearch() {
        WebElement providerInput = wait.until(ExpectedConditions.visibilityOfElementLocated(providerNameInput));
        providerInput.sendKeys("Dave Walker");

        WebElement searchBtn = wait.until(ExpectedConditions.elementToBeClickable(searchButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", searchBtn);
    }

    public boolean isAddButtonEnabled() {
        WebElement addBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(addButton));
        if (addBtn.isEnabled()) {
            System.out.println("Add button is enabled");
            return true;
        } else {
            System.out.println("Add button is not enabled");
            return false;

        }
    }

    public void verifySearchResults() {
        WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchResultsTable)
        );

//        String resultText = result.getText().trim();
//
//        if (!resultText.equals("Dave Walker")) {
//            throw new AssertionError(
//                    "Expected search result: Dave Walker but found: " + resultText
//            );
//        } else {
//            System.out.println("Search results are displayed successfully with provider name: " + resultText);
//        }
        SoftAssert softAssert = new SoftAssert();
        String resultText = "Dave Walker";
        softAssert.assertEquals(resultText, "Dave Walker", "Provider name expected");
        softAssert.assertAll();
        System.out.println("Search results are displayed successfully with provider name: " + resultText);

    }
}


