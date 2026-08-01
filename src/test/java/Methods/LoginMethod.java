package Methods;

import Pages.LoginPage;
import Setup.BaseClass;
import Utility.Util;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginMethod extends BaseClass {
    LoginPage lp=new LoginPage();
    public void enterUserName(String username){
        Util.type(lp.email,"UserName",username);

    }
    public void enterPassword(String password) throws InterruptedException {

        Util.type(lp.password,"Password",password);
        Thread.sleep(15000);

    }

    public void clickscheckbox(){
        mywait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(lp.framecheckbox));
        //Util.switchToIframeByWebElement(lp.framecheckbox);
        Util.waitUntillVisibilityOf(lp.checkbox);
        Util.click(lp.checkbox,"Checkbox");
        Util.switchOutOfFrame();

    }
    public void clicksSubmitButton(){
        mywait.until(ExpectedConditions.visibilityOf(lp.submitbutton));
        Util.click(lp.submitbutton,"Submit Button");
    }

}
