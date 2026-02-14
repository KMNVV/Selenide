package tests;

import org.testng.annotations.Test;

public class SubscriptionsTest extends BaseTest{

    @Test
    public void subscriptionsPage(){
        loginPage.openPage();
        loginPage.login();
        subscriptionsPage.subButClick();
        subscriptionsPage.subPageCheck();
    }
}
