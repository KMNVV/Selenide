package pages;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class ChangeLanguagePage {

    final SelenideElement languageButton = $x("//div[@type='button' and @aria-haspopup='menu']");
    final SelenideElement engBut = $x("//*[text() = 'English']");
    final SelenideElement engTitle = $x("//*[text() = 'Statistics']");
    final SelenideElement ruBut = $x("//*[text() = 'Russian']");
    final SelenideElement ruTitle = $x("//*[text() = 'Статистика']");

    public void langButClick() {
        languageButton.click();
    }

    public void englishLangButtonClick() {
        engBut.click();
    }

    public void engLangEnabled() {
        engTitle.should(exist).shouldBe(visible, Duration.ofSeconds(10));
    }

    public void ruLangButtonClick() {
        ruBut.click();
    }

    public void ruTitleEnabled() {
        ruTitle.should(exist).shouldBe(visible, Duration.ofSeconds(10));
    }
}
