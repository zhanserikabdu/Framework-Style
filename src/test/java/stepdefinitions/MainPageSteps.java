package stepdefinitions;

import io.cucumber.java.en.When;
import pages.MainPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class MainPageSteps {
    private final MainPage mainPage = new MainPage();

    @When("Type {string} into username field")
    public void typeUsername(String data){
        mainPage.usernameInput(data);
    }

    @When("Type {string} into password field")
    public void typePassword(String data){
        mainPage.passwordInput(data);
    }

    @And("Clear the username input")
    public void clearUsername(){
        mainPage.usernameClear();
    }

    @And("Clear the password input")
    public void clearPassword(){
        mainPage.passwordClear();
    }

    @And("Hit the Login button")
    public void clickButton(){
        mainPage.clickLoginButton();
    }

    @Then("Check the error messages: Username is required")
    public void checkTheErrorUsername() {
        Assert.assertFalse(
                mainPage.getErrorMessageText().contains("Username is required"),
                "Error message is incorrect or not displayed."
        );
    }

    @Then("Check the error messages: Password is required")
    public void checkTheErrorPassword() {
        Assert.assertFalse(
                mainPage.getErrorMessageText().contains("Password is required"),
                "Error message is incorrect or not displayed."
        );
    }
}

