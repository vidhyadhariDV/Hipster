package Setup;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.cucumber.java.Scenario;

import java.time.Duration;
import java.util.Properties;

public class BaseClass {
    public static WebDriver webDriver;
    public static WebDriverWait mywait;
    public static Scenario scenario;
    public static Properties properties;
    public static void launchbrowser(String browser){

        if(browser.equalsIgnoreCase("chrome")){
            webDriver=new ChromeDriver();
        }
        else if(browser.equalsIgnoreCase("firefox"))
            webDriver=new FirefoxDriver();
        else if(browser.equalsIgnoreCase("edge"))
            webDriver=new EdgeDriver();
        else
            webDriver=new SafariDriver();
        webDriver.manage().window().maximize();
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        mywait=new WebDriverWait(webDriver,Duration.ofSeconds(20));

    }
    public static void openurl(String url){
        webDriver.get(url);
    }
}
