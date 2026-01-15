package Pages;

import Utils.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LogOut extends BaseClass {

    By profilePicture= By.xpath("//img[@alt=\"profile picture\"]");
    By logoutText= By.xpath("//a[contains(text(),'Logout')]");
    By companyBranding= By.xpath("//img[@alt=\"company-branding\"]");

    public void logout(){
        wait.until(ExpectedConditions.elementToBeClickable(profilePicture)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutText)).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(companyBranding));


    }
}
