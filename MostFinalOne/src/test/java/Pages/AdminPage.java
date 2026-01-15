package Pages;

import Utils.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AdminPage extends BaseClass {

   By adminButton= By.xpath("//ul[@class='oxd-main-menu']//span[text()='Admin']");
   By userManagementDropdown= By.xpath("//nav[@class='oxd-topbar-body-nav']/ul/li/span[text()='User Management ']");
   By addButton= By.xpath("//button[text()=' Add ']");
   By userManagementButton= By.xpath("//span[text()='User Management ']");
   By addUserCanvas= By.xpath("//h6[text()='Add User']");
   By userRoleDropdown= By.xpath("//div[@class='oxd-select-text-input']");
   By adminInDropdown= By.xpath("//div[@role='option']//span[text()='Admin']");
   By employeeNameField=By.xpath("//input[contains(@placeholder,'Type for hint')]");
   By nameProvided= By.xpath("(//span[text()='TestFirst20260115160050  Employee'])[1]");
   By statusDropdown= By.xpath("//div[@class='oxd-select-text oxd-select-text--active']//div[contains(text(),'Select')]");
   By enabledStatus= By.xpath("//div[@role='option']//span[text()='Enabled']");
   By usernameField= By.xpath("(//input[@class=\"oxd-input oxd-input--active\"])[2]");
   By passwordField= By.xpath("(//div[contains(@class,'oxd-input-field')]//input[@type='password'])[1]");
   By confirmPassword=By.xpath("(//div[contains(@class,'oxd-input-field')]//input[@type='password'])[2]");
   By saveButton= By.xpath("//button[@type=\"submit\"]");



   public void adminButton(){
      wait.until(ExpectedConditions.elementToBeClickable(adminButton)).click();
      wait.until(ExpectedConditions.presenceOfElementLocated(userManagementDropdown));

   }

   public void addUserAndVerify(String name, String username,String password, String confirmpassword ){
      wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
      wait.until(ExpectedConditions.presenceOfElementLocated(addUserCanvas));
      wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown)).click();
      wait.until(ExpectedConditions.elementToBeClickable(adminInDropdown)).click();
      wait.until(ExpectedConditions.elementToBeClickable(employeeNameField)).sendKeys(name);
      wait.until(ExpectedConditions.elementToBeClickable(nameProvided)).click();
      wait.until(ExpectedConditions.elementToBeClickable(statusDropdown)).click();
      wait.until(ExpectedConditions.elementToBeClickable(enabledStatus)).click();
      wait.until(ExpectedConditions.elementToBeClickable(usernameField)).sendKeys(username);
      wait.until(ExpectedConditions.elementToBeClickable(passwordField)).sendKeys(password);
      wait.until(ExpectedConditions.elementToBeClickable(confirmPassword)).sendKeys(confirmpassword);
      wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();


   }

}
