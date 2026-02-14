package tests;

import org.testng.annotations.Test;


public class LogOutTest extends BaseTest {

    @Test
    public void logout() {
        loginPage.openPage();
        loginPage.login();
        logOutPage.profileOpen();
        logOutPage.logOutButtonClick();
    }

}
