package stepdefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.DashboardPage;

public class DashboardPageSteps {

    private final DashboardPage dashboardPage = new DashboardPage();

   @Then("validation the tittle Swag Labs in the dashboard")
   public void isResultDisplayed() {
       Assert.assertTrue(dashboardPage.isSwagLabsListDisplayed(),
               "Swag Labs is not displayed");
   }
}
