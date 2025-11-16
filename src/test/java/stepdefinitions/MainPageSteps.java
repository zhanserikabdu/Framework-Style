package stepdefinitions;

import io.cucumber.java.en.When;
import pages.MainPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class MainPageSteps {
    private final MainPage mainPage = new MainPage();

    @Given("the user is on the Login page")
    public void loginPage(){
        mainPage.state().waitForDisplayed();
    }

    @When("type {string} into username field")
    public void typeUsername(String data){
        mainPage.usernameInput(data);
    }

    @And("type {string} into password field")
    public void typePassword(String data){
        mainPage.passwordInput(data);
    }

    @And("clear the username input")
    public void clearUsername(){
        mainPage.usernameClear();
    }

    @And("clear the password input")
    public void clearPassword(){
        mainPage.passwordClear();
    }

    @And("hit the Login button")
    public void clickButton(){
        mainPage.clickLoginButton();
    }

    @Then("check the error messages: Username is required")
    public void checkTheErrorUsername() {
        Assert.assertTrue(
                mainPage.getErrorMessageText().contains("Username is required"),
                "Expected error message 'Username is required' but got: " +
                        mainPage.getErrorMessageText()
        );
    }

    @Then("check the error messages: Password is required")
    public void checkTheErrorPassword() {
        Assert.assertTrue(
                mainPage.getErrorMessageText().contains("Password is required"),
                "Expected error message 'Password is required' but got: "
                        + mainPage.getErrorMessageText()
        );
    }
}

