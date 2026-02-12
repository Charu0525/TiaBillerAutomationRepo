//package com.tiatech.stepdefinitions;
//
//import com.tiatech.pages.LoginPage;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.When;
//
//public class LoginSteps {
//
//    LoginPage loginPage;
//
//    @Given("user navigates to login page")
//    public void NavigateToURL() {
//        com.tiatech.Utils.DriverFactory DriverFactory;
//        com.tiatech.Utils.DriverFactory.getDriver().get("https://tiabilleruat.tiatech.net/login");
//        loginPage = new LoginPage(com.tiatech.Utils.DriverFactory.getDriver());
//    }
//
//    @When("user enters username")
//    public void user_enters_username() {
//        loginPage.login("jayramv2", "Jayaram@54321");
//    }
//
//    @And("user enters password")
//    public void user_enters_password() {
//        loginPage.enterPassword("Jayaram@54321");
//    }
//
//    @And("user clicks on login button")
//    public void user_clicks_login() throws InterruptedException {
//        Thread.sleep(1000);
//        loginPage.clickLogin();
//
//    }
//
//
//}