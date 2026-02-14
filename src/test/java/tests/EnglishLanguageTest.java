package tests;

import org.testng.annotations.Test;


public class EnglishLanguageTest extends BaseTest{

    @Test
    public void engLangTurnOn() {
        loginPage.openPage();
        loginPage.login();
        logOutPage.profileOpen();
        changeLanguagePage.langButClick();
        changeLanguagePage.englishLangButtonClick();
        changeLanguagePage.engLangEnabled();
    }
}
