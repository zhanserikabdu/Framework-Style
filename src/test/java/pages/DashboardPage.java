package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class DashboardPage extends Form {

   private final ILabel swagLabLabel = getElementFactory().getLabel(By.className("app_logo"),
           "Swag Labs");

    public DashboardPage() {
        super(By.className("app_logo"),"Swag Labs");
    }

    public boolean isSwagLabsListDisplayed() {
        return AqualityServices.getConditionalWait().waitFor(() ->
                swagLabLabel.state().isDisplayed(), "Swag Labs is visible");
    }
}

