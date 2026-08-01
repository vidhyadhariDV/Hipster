package Utility;

import Setup.BaseClass;
import io.cucumber.java.Scenario;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class Util extends BaseClass {
    public static void click(WebElement web,String nameOfTheElement){
        try{
            if(web.isDisplayed() && web.isEnabled()){
                web.click();
                scenario.log("Clicked on "+nameOfTheElement);
            }
        }catch (Exception e){
            scenario.log("Unable to click on "+nameOfTheElement);
            e.printStackTrace();
        }
    }
    public static void type(WebElement web,String nameOfTheElement,String textToEnter){
        try{
            if(web.isEnabled() && web.isDisplayed()){
                web.click();
                web.clear();
                web.sendKeys(textToEnter);
                scenario.log("Entered text on "+nameOfTheElement);
            }

        }catch (Exception e){
            scenario.log("Unable to write text on "+nameOfTheElement);
            e.printStackTrace();
        }
    }
    public static void takesScreenshotInBytes(WebDriver webDriver){
        TakesScreenshot ts=(TakesScreenshot) webDriver;
        byte[] screenshot=ts.getScreenshotAs(OutputType.BYTES);
        scenario.attach(screenshot,"image/png",scenario.getName());
        scenario.log("scenerio failed");

    }
    public static String getTextFromWebElement(WebElement web,String nameOfthewebElement){
        try {
                scenario.log("Text is returned from webelement:" + nameOfthewebElement);
                return web.getText();
        }catch (Exception e){
                scenario.log("Text cannot be returned from webelement:"+nameOfthewebElement);
                e.printStackTrace();
                return " ";
            }

    }
    public static void switchToIframeByName(String iframeName){
        try{
            webDriver.switchTo().frame(iframeName);
            scenario.log("switched to frame");
        }catch (Exception e){
            scenario.log("Cant switch to iframe by name");
            e.printStackTrace();
        }
    }
    public static void switchOutOfFrame(){
        try{
            webDriver.switchTo().defaultContent();
            scenario.log("switched out of iframe");
        } catch (Exception e) {
                scenario.log("cant come out of frame");
                e.printStackTrace();
            }
        }
        public static void switchToIframeByWebElement(WebElement web){
        try{
            webDriver.switchTo().frame(web);
            scenario.log("switched to iframe by webelement");
        } catch (Exception e) {
            scenario.log("cant switch to iframe by webelement");
            e.printStackTrace();
        }
        }
        public static void waitUntillVisibilityOf(WebElement web){
        try{
            mywait.until(ExpectedConditions.visibilityOf(web));
        }catch (Exception e){
            e.printStackTrace();
        }
        }
        public static void  javascriptclick(WebElement web){
        try{
            JavascriptExecutor js=(JavascriptExecutor) webDriver;
            js.executeScript("arguments[0].click();",web);
            scenario.log("javascript click is executed");
        }catch(Exception e){
            scenario.log("unable to click"+web);
            e.printStackTrace();
        }
        }
        public static void doubleclickmouse(WebElement web){
        try {
            Actions act = new Actions(webDriver);
            act.moveToElement(web)
                    .pause(Duration.ofMillis(500))
                    .doubleClick()
                    .perform();
        }catch(Exception e){
            scenario.log("unable to perform double click");
            e.printStackTrace();
        }

        }
    public static void scrollIntoView(WebElement web) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) webDriver;
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", web);
        }catch (Exception e){
            scenario.log("scrolled till the element is visible");
            e.printStackTrace();
        }
    }
    public static void jsSendKeys(WebElement web, String value) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) webDriver;
            js.executeScript("arguments[0].value=arguments[1];", web, value);
        } catch (Exception e) {
            scenario.log("Entered text through javascript sendkeys");
            e.printStackTrace();
        }
    }
}
