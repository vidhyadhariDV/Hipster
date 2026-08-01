package Methods;

import Pages.HomePage;
import Setup.BaseClass;
import Utility.Util;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.tracing.opentelemetry.SeleniumSpanExporter;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomeMethod extends BaseClass {
    HomePage hp = new HomePage();

    public void opencalendarmodule() throws InterruptedException {
        Thread.sleep(5000);
        mywait.until(ExpectedConditions.visibilityOf(hp.calendar));
        Util.click(hp.calendar, "calendar icon");
        mywait.until(ExpectedConditions.elementToBeClickable(hp.nextmonth));
        Util.click(hp.nextmonth, "next month");
    }

    public void selectdate() {

        Util.click(hp.date, "date");
    }

    public void selectslot() throws InterruptedException {
        Thread.sleep(5000);
        Util.scrollIntoView(hp.rowcol);
        mywait.until(ExpectedConditions.visibilityOf(hp.rowcol));
        Util.doubleclickmouse(hp.rowcol);
        mywait.until(ExpectedConditions.visibilityOf(hp.rightbar));
        /*mywait.until(ExpectedConditions.visibilityOf(hp.slot));
        Util.click(hp.slot,"slot");
        for(WebElement bookTime: hp.slottime) {
            if (bookTime.getText().trim().equalsIgnoreCase("4:45 PM")) {

                mywait.until(ExpectedConditions.elementToBeClickable(bookTime));
                bookTime.click();
                break;
            }
        }*/

    }

    public void searchname(String customer1) {
        mywait.until(ExpectedConditions.visibilityOf(hp.search));
        Util.type(hp.search, "name of the customer", customer1);
        mywait.until(ExpectedConditions.visibilityOfAllElements(hp.paxNameFromList));
        Util.click(hp.paxNameFromList, "pax name selected");

    }


    public void selectservice(String service) {
        boolean selected = false;
        for (int i = 0; i < 3 && !selected; i++) {
            try {
                mywait.until(ExpectedConditions.visibilityOf(hp.searchService));
                Util.type(hp.searchService, "search service", service);
                mywait.until(ExpectedConditions.visibilityOfAllElements(hp.servicelist));
                for (WebElement res1 : hp.servicelist) {
                    if (res1.getText().trim().equalsIgnoreCase(service)) {
                        Util.scrollIntoView(res1);
                        mywait.until(ExpectedConditions.elementToBeClickable(res1));
                        Util.click(res1, "service selection");
                        selected = true;
                        break;
                    }
                }
            } catch (StaleElementReferenceException e) {
                System.out.println("Retrying because of stale element...");
                hp = new HomePage();   // recreate PageFactory elements
            }
        }

        if (!selected) {
            throw new RuntimeException("Unable to select service: " + service);
        }
    }

    public void addservices()  {
        mywait.until(ExpectedConditions.elementToBeClickable(hp.addservice));
        Util.click(hp.addservice, "Add Service");

    }

    public void addpax() {
        Util.click(hp.addpax, "Add pax");
    }

    public void addguest(String customer2)  {
        Util.scrollIntoView(hp.addguest);
        mywait.until(ExpectedConditions.elementToBeClickable(hp.addguest));
        Util.type(hp.addguest, "guest name", customer2);
    }

    public void bookappointment() {
        Util.scrollIntoView(hp.bookAppointment);
        Util.click(hp.bookAppointment, "Book Appoinment");
    }

    public boolean confirm() {
        if (hp.confirmmessage.isDisplayed())
            return true;
        else
            return false;
    }

    public void checkin() {
        Util.click(hp.checkin, "Check In");
    }

    public void checkout() {
        mywait.until(ExpectedConditions.elementToBeClickable(hp.checkout));
        Util.click(hp.checkout, "Check Out");
    }

    public void gotopayments() {
        mywait.until(ExpectedConditions.elementToBeClickable(hp.gotopayments));
        Util.click(hp.gotopayments, "Go To Payments");
    }

    public void amounttocharge(String amount) {
        mywait.until(ExpectedConditions.elementToBeClickable(hp.AmountToCharge));
        hp.AmountToCharge.clear();
        Util.type(hp.AmountToCharge, "Amount to charge", amount);
    }

    public void cash() {
        mywait.until(ExpectedConditions.elementToBeClickable(hp.cash));
        Util.click(hp.cash, "cash");
    }

    public void cashamountreceived(String amount) {
        mywait.until(ExpectedConditions.elementToBeClickable(hp.amountrecevied));
        Util.type(hp.amountrecevied, "amount received via cash", amount);
    }

    public void confirmbutton() {
        mywait.until(ExpectedConditions.elementToBeClickable(hp.confirm));
        Util.click(hp.confirm, "confirm button");
    }

    public void gpayamount() {
        mywait.until(ExpectedConditions.elementToBeClickable(hp.gpay));
        Util.click(hp.gpay, "gpay amount");
    }

    public void referencenum(String ref) {
        mywait.until(ExpectedConditions.elementToBeClickable(hp.refnumber));
        Util.type(hp.refnumber, "reference number", ref);
    }

    public void menu() {
        mywait.until(ExpectedConditions.elementToBeClickable(hp.menuicon));
        Util.click(hp.menuicon, "menu icon");
    }

    public boolean invoicecheck() {
        if (hp.invoice.isDisplayed())
            return true;
        else
            return false;

    }

    public boolean bookingcreation() {
        try {
            mywait.until(ExpectedConditions.visibilityOf(hp.booking));
            return hp.booking.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean paymentsuccess() {
        try {
            mywait.until(ExpectedConditions.visibilityOf(hp.paymentsuccess));
            return hp.paymentsuccess.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean lastconfirmation()  {
        if (hp.closed.isDisplayed())
            return true;
        else
            return false;
    }
}

