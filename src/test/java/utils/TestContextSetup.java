package utils;

import managers.PageObjectManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

//TestContextSetup is a utility class that initializes and manages the WebDriver,
// PageObjectManager, and browser setup to provide a shared test context across scenarios.


public class TestContextSetup {
    public WebDriver driver;
    public PageObjectManager pageObjectManager;
    public BaseTest baseTest;
    private static final Logger logger = LoggerFactory.getLogger(TestContextSetup.class);

    public TestContextSetup() {
        baseTest = new BaseTest();
        driver = baseTest.initializeDriver();  // Ensures WebDriver is initialized
        pageObjectManager = new PageObjectManager(driver);  // Initializes PageObjectManager
    }

    public void openApplication(String url) {
        if (url == null || url.isEmpty()) {
            throw new IllegalArgumentException("URL cannot be null or empty");
        }

        driver.get(url);

        // Wait until the page loads completely
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(webDriver -> ((JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState").equals("complete"));
    }
}
