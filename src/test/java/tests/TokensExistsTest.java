package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TokensExistsTest extends BaseTest {

    @DataProvider(name = "tokenNames")
    public Object[][] tokenData() {
        return new Object[][]{
                {"USDC"},
                {"USDT"},
                {"BTC"},
                {"BNB"},
                {"ETH"},
        };
    }

    @Test(dataProvider = "tokenNames")
    public void checkTokens(String name) {
        loginPage.openPage();
        loginPage.login();
        statisticsPage.usdttokenExist(name);
    }
}
