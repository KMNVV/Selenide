package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class StatisticsPage {
    final SelenideElement pageTitle = $x("//*[text()='Статистика']");
    final ElementsCollection tokens = $$x("//tr");

    public void pageOpen() {
        pageTitle.should(exist).shouldBe(visible, Duration.ofSeconds(10));
    }

    public void usdttokenExist(String name) {
        tokens.findBy(text(name)).shouldBe(visible, Duration.ofSeconds(2));
    }
}