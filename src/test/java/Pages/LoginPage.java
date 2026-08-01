package Pages;

import Setup.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass {
    public LoginPage(){
        PageFactory.initElements(webDriver,this);
    }
    @FindBy(xpath="//input[@placeholder='Enter Email']")
    public WebElement email;
    @FindBy(xpath = "//input[@placeholder='Enter Password']")
    public WebElement password;
    @FindBy(xpath="//iframe[@title='reCAPTCHA']")
    public WebElement framecheckbox;
    @FindBy(xpath = "//div[@class='recaptcha-checkbox-border']")
    public WebElement checkbox;
    @FindBy(xpath = "//button[text()='Login']")
    public WebElement submitbutton;

}
