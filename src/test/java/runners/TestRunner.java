package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        plugin = {"pretty"},
        glue = {"stepdefinitions", "hooks"},
        features = {"src/test/java/features"}
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

    public static void main(String[] args) {
        String branchName = System.getProperty("SEARCH_TERM");
        if (branchName != null) {
            System.out.println("Branch Name is: " + branchName);
        } else {
            System.out.println("BRANCH_NAME is not defined.");
        }
    }
}

