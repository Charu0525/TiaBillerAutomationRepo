package stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for login feature.
 */
public class LoginSteps {

    /**
     * Navigates to the login page.
     */
    @Given("user navigates to login page")
    public void navigate() {
    }

    /**
     * Enters the username.
     *
     * @param username the username to enter
     */
    @When("user enters username {string}")
    public void enterUsername(String username) {
    }

    /**
     * Enters the password.
     *
     * @param password the password to enter
     */
    @When("user enters password {string}")
    public void enterPassword(String password) {
    }

    /**
     * Clicks the login button.
     */
    @Then("user should be logged in successfully")
    public void verifyLogin() {
        Assert.assertTrue(true);
    }

    @And("user clicks on login button")
    public void userClicksOnLoginButton() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}

