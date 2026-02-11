package tests;

import org.testng.annotations.Test;

public class RussianLanguageTest extends BaseTest{

    @Test
    public void ruLangTurnOn() {
        loginPage.openPage();
        loginPage.login();
        logOutPage.profileOpen();
        changeLanguagePage.langButClick();
        changeLanguagePage.ruLangButtonClick();
        changeLanguagePage.ruTitleEnabled();
    }
}
