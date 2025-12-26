package PageObject;

import ExtentReporter.ExtentLogger;
import Utils.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BaseClass {
    By username= By.xpath("//input[@name='username']");
    By password= By.xpath("//input[@type='password']");
    By loginButton= By.xpath("//button[@type='submit']");


    public void username() throws InterruptedException {
        Thread.sleep(3000);
        wait.until(ExpectedConditions.elementToBeClickable(username)).sendKeys("Admin");
        ExtentLogger.pass("Username Entered: Admin");
    }

    public void password(){
        wait.until(ExpectedConditions.elementToBeClickable(password)).sendKeys("admin123");
        ExtentLogger.pass("Password Entered: admin123");

    }
    public void loginButton(){
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        ExtentLogger.pass("Login button clicked successfully");


    }
}
