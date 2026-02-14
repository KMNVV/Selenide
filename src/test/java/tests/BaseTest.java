package tests;

import com.codeborne.selenide.Configuration;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.*;



import static com.codeborne.selenide.Selenide.*;

public class BaseTest {
    LoginPage loginPage;
    StatisticsPage statisticsPage;
    LogOutPage logOutPage;
    SubscriptionsPage subscriptionsPage;
    ChangeLanguagePage changeLanguagePage;

    @BeforeMethod
    public void setup() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        Configuration.headless = false;
        Configuration.baseUrl = "https://test.skyrexio.com/login";

        loginPage = new LoginPage();
        statisticsPage = new StatisticsPage();
        logOutPage = new LogOutPage();
        subscriptionsPage = new SubscriptionsPage();
        changeLanguagePage = new ChangeLanguagePage();
    }

    @AfterMethod
    public void close() {
        clearBrowserCookies();
        clearBrowserLocalStorage();
        closeWebDriver();
    }
}
