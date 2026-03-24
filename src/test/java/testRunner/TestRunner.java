package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/feature", // Location of feature files
        glue = {"stepDefinitions"},         // Step definitions package
        monochrome = true,                  // Console output formatting (readable)
        dryRun = false,                     // Set to true to validate steps without actual execution
        tags = "@smoke",                   // Filters scenarios to run only those tagged with @sanity
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:", // Extent report plugin
                "rerun:target/failed_scenarios.txt"                                     // Rerun file for failed scenarios
        }
)
public class TestRunner extends AbstractTestNGCucumberTests {
    
}
