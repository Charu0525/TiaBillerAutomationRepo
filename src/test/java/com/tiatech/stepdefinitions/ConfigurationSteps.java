package com.tiatech.stepdefinitions;

import com.tiatech.hooks.Hooks;
import com.tiatech.pages.ConfigurationPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class ConfigurationSteps {

    private final WebDriver driver;
    private final ConfigurationPage configurationPage;

    public ConfigurationSteps() {
        this.driver = Hooks.getDriver();                 // ✅ assign to class field
        this.configurationPage = new ConfigurationPage(driver); // ✅ initialize page
    }

    @Given("user is logged into TiaStat application")
    public void userIsLoggedIn() {
        // Login handled in Hooks or Background
    }

    @When("user opens menu bar and navigates to Referring Provider Management")
    public void userOpensMenuBarAndNavigatesToReferringProviderManagement() throws InterruptedException {
        Thread.sleep(1000); // Temporary wait for page load - replace with proper wait
        configurationPage.openConfigurationPage();
    }

    @Then("Referring Provider Management page should be displayed")
    public void referringProviderManagementPageShouldBeDisplayed() {
        configurationPage.verifyConfigurationPage();
    }
}
