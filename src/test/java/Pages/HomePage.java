package Pages;

import Setup.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class HomePage extends BaseClass {
    public HomePage() {

        PageFactory.initElements(webDriver, this);
    }
    @FindBy(xpath = "//a[text()='Home']")
    public WebElement homeheader;
    @FindBy(xpath = "//button[contains(@class,'home_calendarShown')]//*[local-name()='svg']")
    public WebElement calendar;
    @FindBy(xpath = "//button[@aria-label='Next Month']")
    public WebElement nextmonth;
    @FindBy(xpath = "//div[@aria-label='Choose Wednesday, August 12th, 2026']")
    public WebElement date;
    @FindBy(xpath="//input[contains(@placeholder,'Search or create customer')]")
    public WebElement search;
    @FindBy(xpath="//div[contains(@class,'rightsidebar_customerItem')]//p//span")
    public WebElement paxNameFromList;
    @FindBy(xpath = "//div[contains(@class,'rightsidebar_customerItem')]//span")
    public List<WebElement> searchresults;
    @FindBy(xpath = "//input[@placeholder='Search Services']")
    public WebElement searchService;
    @FindBy(xpath="//div[contains(@class,'rightsidebar_serviceList')]//li//span")
    public List<WebElement> servicelist;
    @FindBy(xpath = "//button[text()='Add Client:  pax1']")
    public WebElement addpaxclient;
    @FindBy(xpath="//button[text()='Add Service']")
    public WebElement addservice;
    @FindBy(xpath="//button[text()='Add Pax']")
    public WebElement addpax;
    @FindBy(xpath = "//div[text()='Room has another booking at this time']")
    public WebElement error;
    @FindBy(xpath="//input[@placeholder='Guest1 (Optional)']")
    public WebElement addguest;
    @FindBy(xpath = "//button[text()='Book Appointment']")
    public WebElement bookAppointment;
    @FindBy(xpath = "//button[text()='Check-in']")
    public WebElement checkin;
    @FindBy(xpath = "//button[text()='Check-out']")
    public WebElement checkout;
    @FindBy(xpath = "//button[text()='Go to Payments']")
    public WebElement gotopayments;
    @FindBy(xpath = "//button[text()='PAYNOW']")
    public WebElement paynow;
    @FindBy(xpath="//input[contains(@class,'rightsidebar_tipInput')]")
    public WebElement AmountToCharge;
    @FindBy(xpath = "//button[text()='CASH']")
    public WebElement cash;
    @FindBy(xpath = "//input[@placeholder='0.00']")
    public WebElement amountrecevied;
    @FindBy(xpath = "//button[text()='Confirm']")
    public WebElement confirm;
    @FindBy(xpath = "//div[text()='The amount received must be at least the amount due.']")
    public WebElement errormessage;
    @FindBy(xpath = "//button[text()='GPAY']")
    public WebElement gpay;
    @FindBy(xpath = "//input[@placeholder='e.g. Transaction #']")
    public WebElement refnumber;
    @FindBy(xpath="//img[@alt='menu']")
    public WebElement menuicon;
    @FindBy(xpath="//li[text()='Download PDF Invoice']")
    public WebElement invoice;
    @FindBy(xpath="//div[text()='Booking Created Successfully!']")
    public WebElement booking;
    @FindBy(xpath = "//div[text()='Payment Success!']")
    public WebElement paymentsuccess;
    @FindBy(xpath = "//div[contains(@class,'rightSidebarFilter')]")
    public WebElement rightbar;
    @FindBy(xpath="//div[@class='dropdownToggle  cursor-pointer']")
    public WebElement slot;
    @FindBy(xpath="//div[@class='dropdownToggle  cursor-pointer']/following::ul//li//span")
    public  List<WebElement> slottime;
    @FindBy(xpath="//div[contains(@class,'rightsidebar_rightSidebar')]")
    public WebElement getRightbar;
    @FindBy(xpath="//td[@rowspan='1' and @data-row='62' and @data-col='3']")
    public WebElement rowcol;
    @FindBy(xpath="//h5//i[contains(text(),'#')]")
    public WebElement closed;
    @FindBy(xpath="//div[contains(@class,'rightsidebar_overlappingErrorContainer')]")
    public WebElement overlay;
    @FindBy(xpath="//div[contains(@class,'rightsidebar_divHeight')]")
    public WebElement scroll;
    @FindBy(xpath = "//p[text()='confirmed']")
    public WebElement confirmmessage;
    @FindBy(xpath = "//p[text()='completed']")
    public WebElement completed;
}
