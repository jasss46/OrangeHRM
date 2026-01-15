package TestCases;

import Pages.AdminPage;
import Pages.LogOut;
import Pages.LoginPage;
import Utils.BaseClass;
import org.testng.annotations.Test;

public class AddCandidateTestCase extends BaseClass {

@Test
   public void addNewCandidate(){
LoginPage login= new LoginPage();
AdminPage adminpage= new AdminPage();
   LogOut logout= new LogOut();

login.enterUsername("Admin");
login.enterPassword("admin123");
login.enterSubmitButton();
login.logoPresence();

adminpage.adminButton();
adminpage.addUserAndVerify("Test","Tesing","happy@1234","happy@1234");
logout.logout();

   }



}
