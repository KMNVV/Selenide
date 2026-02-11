package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class LogOutPage {

    final SelenideElement profileButton = $("[class = 'lucide lucide-user-cog tw-cursor-pointer']");
    final SelenideElement logoutButton = $x("//*[text() = 'Выйти']");

    public void profileOpen() {
        profileButton.click();
    }

    public void logOutButtonClick() {
        logoutButton.click();
    }

}
