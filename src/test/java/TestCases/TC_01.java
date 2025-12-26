package TestCases;
import PageObject.LoginPage;

import Utils.BaseClass;
import org.testng.annotations.Test;

public class TC_01 extends BaseClass {


@Test
    public void login() throws InterruptedException {
        LoginPage getlogin= new LoginPage();
        getlogin.username();
        getlogin.password();
        getlogin.loginButton();

    }
}
