package TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/Cleartrip.feature",
        glue = "steps",
        dryRun = false,
//        dryRun = true,
        plugin = {"pretty", "html:target/reports/testreport.html"}
)

public class AppTest {
}