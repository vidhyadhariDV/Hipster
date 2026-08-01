package Setup;

import Utility.Util;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.messages.ndjson.internal.com.fasterxml.jackson.databind.ser.Serializers;
import org.openqa.selenium.TakesScreenshot;

import java.io.*;
import java.util.Properties;

public class Hooks extends BaseClass {

    @Before
    public void launchingbrowser(Scenario scenario) throws IOException {
        BaseClass.scenario=scenario;
        properties=new Properties();
        FileInputStream file=new FileInputStream("src/test/resources/config.properties");
        properties.load(file);
        launchbrowser(properties.getProperty("browser"));
        openurl(properties.getProperty("url"));
    }
    @After
    public  void teardown(Scenario scenario){
        if(scenario.isFailed()){
            Util.takesScreenshotInBytes(webDriver);
        }
        webDriver.quit();
    }
}
