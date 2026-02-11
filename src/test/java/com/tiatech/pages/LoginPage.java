package com.tiatech.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;
    @FindBy(id = "username")
    WebElement username;
    @FindBy(id = "password")
    WebElement password;
    @FindBy(xpath = "//button[contains(normalize-space(), 'Log')]")
    WebElement loginBtn;
    @FindBy(xpath = "//button[@aria-label='Create Claims']")
    WebElement createClaims;
    @FindBy(xpath = "//input[@name='practiceName']")
    WebElement selectPractice;
    @FindBy(xpath = "//input[@name='fromDate']")
    WebElement fromDate;
    @FindBy(xpath = "//input[@name='toDate']")
    WebElement tillDate;
    @FindBy(xpath = "//button[contains(text(),'Search')]")
    WebElement search;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickOnCreateClaims() {
        wait.until(ExpectedConditions.visibilityOf(createClaims));
        Actions actions = new Actions(driver);
        actions.moveToElement(createClaims).click().perform();


    }

    public void clickOnPracticeDrpDwn() {
        wait.until(ExpectedConditions.visibilityOf(selectPractice));


    }

    public void clearFromDate() {
        wait.until(ExpectedConditions.elementToBeClickable(fromDate));
        fromDate.clear();

    }

    public void clearTillDate() {

        wait.until(ExpectedConditions.elementToBeClickable(tillDate));
        tillDate.clear();

    }


    public void clickSearch() {
        wait.until(ExpectedConditions.visibilityOf(search));
        search.click();
    }


    public void enterUsername(String uname) {
        wait.until(ExpectedConditions.visibilityOf(username));
        username.sendKeys(uname);
    }

    public void enterPassword(String pwd) {
        wait.until(ExpectedConditions.visibilityOf(password));
        password.sendKeys(pwd);
    }

    public void clickLogin() throws InterruptedException {

        //wait.until(ExpectedConditions.visibilityOf(loginBtn));
        Thread.sleep(1000);
        loginBtn.click();

    }
}