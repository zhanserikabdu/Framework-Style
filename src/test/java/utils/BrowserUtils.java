package utils;

import aquality.selenium.browser.AqualityServices;
import lombok.experimental.UtilityClass;

@UtilityClass
public class BrowserUtils {

    public void navigateBack(){
        AqualityServices.getBrowser().goBack();
    }

    public void switchToFrame(String id){
        AqualityServices.getBrowser().getDriver().switchTo().frame(id);
    }

    public void switchToDefaultContent(){
        AqualityServices.getBrowser().getDriver().switchTo().defaultContent();
    }
}
