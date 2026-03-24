package pageObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import reuableComponent.SeleniumHelper;

public class LoginPage extends SeleniumHelper {
    WebDriver driver;
    public LoginPage(WebDriver driver){
        super(driver);
        this.driver= driver;
    }
}
