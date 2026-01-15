package Pages;

import Utils.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BaseClass {

    By userName = By.xpath("//input[@name='username']");
    By password = By.xpath("//input[@name='password']");
    By submitButton = By.xpath("//button[@type='submit']");
    By websiteLogo= By.xpath("//img[@alt='client brand banner']");


    public void enterUsername(String name1) {
        wait.until(ExpectedConditions.elementToBeClickable(userName)).sendKeys(name1);
    }

    public void enterPassword(String name2) {
        wait.until(ExpectedConditions.elementToBeClickable(password)).sendKeys(name2);
    }

    public void enterSubmitButton() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    public void logoPresence(){
        wait.until(ExpectedConditions.presenceOfElementLocated(websiteLogo));
    }


}
