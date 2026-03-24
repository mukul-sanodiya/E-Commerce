package dataprovider;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigFileReader {

    private static final Logger logger = LoggerFactory.getLogger(ConfigFileReader.class);
    private Properties properties;
    private static final String CONFIG_PATH = "src/test/resources/Config";
    private static final String DEFAULT_ENV = "QA";

    public ConfigFileReader() {
        String environment = DEFAULT_ENV;
        String propertyFilePath = CONFIG_PATH + "config_" + environment + ".properties";

        try (BufferedReader reader = new BufferedReader(new FileReader(propertyFilePath))) {
            properties = new Properties();
            properties.load(reader);
        } catch (FileNotFoundException e) {
            throw new RuntimeException("Config File is not present " + e);
        } catch (IOException e) {
            throw new RuntimeException("Error in config file " + e);
        }
    }


    // property read


    public String getProperty(String key) {

        String value= properties.getProperty(key);
        if(value == null || value.trim().isEmpty()){
            throw new RuntimeException("Property "+ key + "not found in config file");
        }
        return value;
    }
    public int getIntProperty(String key){
        return Integer.parseInt(getProperty(key));
    }
    public long getLongProperty(String key){
        return Long.parseLong(getProperty(key));
    }
    public boolean getBooleanProperty(String key){
        return Boolean.parseBoolean(getProperty(key));
    }

//    url=https://www.facebook.com/
//    browser=chrome
//    pageLoadTime=10
//    implicitWait=10
//    explicitWait=10

    public String getUrl(){
        return getProperty("url");
    }
    public String getBrowser(){
        return getProperty("browser");
    }
    public int getPageLoadTime(){
        return Integer.parseInt(getProperty("pageLoadTime"));
    }
    public int getImplicitWait(){
        return Integer.parseInt(getProperty("implicitWait"));
    }
    public int getExplicitWait(){
        return Integer.parseInt(getProperty("explicitWait"));
    }
}
