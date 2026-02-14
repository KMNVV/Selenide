package pages;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class SubscriptionsPage {
    final SelenideElement subButton = $("[class = 'lucide lucide-banknote-arrow-up']");
    final SelenideElement subPage = $x("//*[text()='Подписка Skyrexio']");

    public void subButClick() {
        subButton.click();
    }

    public void subPageCheck() {
        subPage.should(exist).shouldBe(visible, Duration.ofSeconds(10));
    }

}
