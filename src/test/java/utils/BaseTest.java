package utils;

import managers.FileReaderManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class BaseTest{

    public WebDriver driver;
    public long implicitWait;
    public long pageLoadTimeout;

    public WebDriver initializeDriver() {
        if (driver == null) {
            String browser = FileReaderManager.getInstance().getConfigFileReader().getBrowser();

            if (browser.equalsIgnoreCase("Chrome")) {
                ChromeOptions options = new ChromeOptions();
                options.setAcceptInsecureCerts(true);
                driver = new ChromeDriver(options);
            } else if (browser.equalsIgnoreCase("Firefox")) {
                driver = new FirefoxDriver();
            } else if (browser.equalsIgnoreCase("Edge")) {
                driver = new EdgeDriver();
            }

            driver.manage().window().maximize();
            driver.get(FileReaderManager.getInstance().getConfigFileReader().getUrl());
            implicitWait = FileReaderManager.getInstance().getConfigFileReader().getImplicitWait();
            pageLoadTimeout = FileReaderManager.getInstance().getConfigFileReader().getPageLoadTime();
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoadTimeout));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
            driver.manage().deleteAllCookies();
        }
        return driver;
    }
}
