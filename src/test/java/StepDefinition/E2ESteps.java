package StepDefinition;

import Methods.HomeMethod;
import Methods.LoginMethod;
import Setup.BaseClass;
import Utility.Util;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class E2ESteps extends BaseClass {
    LoginMethod lm=new LoginMethod();
    HomeMethod hm=new HomeMethod();
    @Given("the user is on the Login page")
    public void the_user_is_on_the_login_page() {
        Assert.assertEquals(webDriver.getTitle(),"NatureLand - Outlet");
    }
    @When("the user logs in with valid username and password")
    public void the_user_logs_in_with_valid_username_and_password() throws InterruptedException {
        lm.enterUserName(properties.getProperty("username"));
        lm.enterPassword(properties.getProperty("password"));
        lm.clicksSubmitButton();
    }

    @When("the user opens the Calendar module")
    public void the_user_opens_the_calendar_module() throws InterruptedException {
        hm.opencalendarmodule();
    }
    @And("creates a new booking for passengers")
    public void creates_a_new_booking_for_passengers() throws InterruptedException {
        hm.selectdate();
        hm.selectslot();

    }
    @And("add first service for Passenger")
    public void adds_services_for_passenger() {
        hm.searchname("pax 1");
        hm.selectservice("60 Mins Promo - 60mins Body Therapy");

    }
    @And("add second service for Passenger")
        public void add_second_service_for_Passenger()  {
        hm.addservices();
        hm.selectservice("Body Therapy (100% Plant Based Oil)");
    }
    @And("add first service for Passenger2")
    public void adds_service_for_passenger()  {
        hm.addpax();
        hm.addguest("pax2");
        hm.bookappointment();
    }
    @And("proceeds to checkout")
    public void proceeds_to_checkout() {

        hm.checkin();
        hm.checkout();
    }
    @And("makes a partial payment using Cash")
    public void makes_a_partial_payment_using_cash()  {
        hm.gotopayments();
        hm.amounttocharge("20");
        hm.cash();
        hm.cashamountreceived("20");
        hm.confirmbutton();
    }
    @And("pays the remaining balance using another payment method")
    public void pays_the_remaining_balance_using_another_payment_method() {
        hm.gpayamount();
        hm.referencenum("refnumber");
        hm.confirmbutton();
    }
    @Then("the booking should be created successfully")
    public void the_booking_should_be_created_successfully() {
            Assert.assertTrue(hm.bookingcreation());
    }
    @Then("the payment should be completed successfully")
    public void the_payment_should_be_completed_successfully() {
        Assert.assertTrue(hm.paymentsuccess());

    }
    @Then("a confirmation message should be displayed")
    public void a_confirmation_message_should_be_displayed()  {
        Assert.assertTrue(hm.lastconfirmation());
    }

}
