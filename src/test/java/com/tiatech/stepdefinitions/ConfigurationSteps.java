package com.tiatech.stepdefinitions;

import com.tiatech.hooks.Hooks;
import com.tiatech.pages.ConfigurationPage;
import com.tiatech.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ConfigurationSteps {

    private final WebDriver driver;
    private final ConfigurationPage configurationPage;
    private final LoginPage loginPage;

    public ConfigurationSteps() {
        this.driver = Hooks.getDriver();                 // driver from Hooks
        this.loginPage = new LoginPage(driver);          // ✅ FIX
        this.configurationPage = new ConfigurationPage(driver);
    }

    @Given("user is logged into TiaStat application")
    public void userIsLoggedIn() {
        // optional: can be handled in Background or Hooks
    }

    @Given("user logins with valid credentials")
    public void user_logs_in_with_valid_credentials() throws InterruptedException {
        loginPage.login("jayrambv2", "Jayaram@54321");

    }

    @And("Provider search fields should be visible")
    public void providerSearchFieldsShouldBeVisible() {
        configurationPage.areSearchElementsVisible();
        Assert.assertTrue(configurationPage.areSearchElementsVisible(), "Provider search fields are not visible");
    }

    @And("Add button should be enabled")
    public void addButtonShouldBeEnabled() {
        configurationPage.isAddButtonEnabled();
        Assert.assertTrue(configurationPage.isAddButtonEnabled(), "Add button is not enabled");
    }

    @When("user opens menu bar and navigates to Referring Provider Management")
    public void userOpensMenuBarAndNavigatesToReferringProviderManagement() {
        configurationPage.openConfigurationPage();
    }

    @Then("Referring Provider Management page should be displayed")
    public void referringProviderManagementPageShouldBeDisplayed() {
        configurationPage.verifyConfigurationPage();
    }

    @And("Enter the provider details and click on search button")
    public void enterTheProviderDetailsAndClickOnSearchButton() {
        configurationPage.enterProviderDetailsAndSearch();

    }

    @Then("user should be able to see the search results")
    public void userShouldBeAbleToSeeTheSearchResults() {
        configurationPage.verifySearchResults();
    }
}
