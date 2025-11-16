package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class MainPage extends Form {

    private final ITextBox usernameInput = getElementFactory().getTextBox(By.id("user-name"),
            "Username Input");
    private final ITextBox passwordInput = getElementFactory().getTextBox(By.id("password"),
            "Password Input");
    private final IButton loginButton = getElementFactory().getButton(By.name("login-button"),
            "Login button");
    private final ITextBox errorMessage = getElementFactory().getTextBox(By.cssSelector(".error-message-container.error"),
            "Error message");


    public MainPage() {
        super(By.xpath("//div[@class='login_logo' and text()='Swag Labs']"), "Swag Labs");
    }

    public void usernameInput(String data){
        usernameInput.type(data);
    }

    public void passwordInput(String data){
        passwordInput.type(data);
    }

    public void usernameClear(){ usernameInput.clearAndType(" "); }

    public void passwordClear(){ passwordInput.clearAndType(" ");}

    public void clickLoginButton(){
        loginButton.click();
    }

    public String getErrorMessageText() {
        return errorMessage.getText();
    }


}
