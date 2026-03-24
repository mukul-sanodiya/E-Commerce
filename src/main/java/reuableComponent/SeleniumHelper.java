package reuableComponent;

import managers.FileReaderManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class SeleniumHelper {

    private WebDriver driver;
    private WebDriverWait wait;
    String parent;
    private static final long EXPLICIT_WAIT = FileReaderManager.getInstance().getConfigFileReader().getExplicitWait();
    private static final Logger logger = LoggerFactory.getLogger(SeleniumHelper.class);

    public SeleniumHelper(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
    }
}
