package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/feature/dashboard.feature", // path to your feature file
        glue = {"steps"},                                    // package containing step definitions
        plugin = {"pretty", "html:target/cucumber-report.html"},
        monochrome = true
)
public class TestRunner {
}

//terminal run : mvn test -Dcucumber.features=src/test/java/feature -Dcucumber.glue=steps