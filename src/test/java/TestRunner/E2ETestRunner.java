package TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;



@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/Feature",
        glue={"Setup","StepDefinition"},
        plugin = {"pretty",
                "html:target/cucumber_reports.html",
        }
)

public class E2ETestRunner {
}
