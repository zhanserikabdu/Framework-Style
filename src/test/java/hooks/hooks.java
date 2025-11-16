package hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.Browser;
import utils.SettingsTestData;
import static aquality.selenium.browser.AqualityServices.getBrowser;

public class hooks {

    @Before
    public void setup(){
        Browser browser = AqualityServices.getBrowser();
        browser.maximize();
        browser.goTo(SettingsTestData.getEnvData().getHost());
    }

    /**@After
    public void teardown(){
        getBrowser().quit();
    }**/

}
