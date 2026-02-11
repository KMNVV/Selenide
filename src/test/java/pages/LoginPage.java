package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class LoginPage {
    final SelenideElement userInput = $("[id='email']");
    final SelenideElement passwordInput = $("[id='password']");
    final SelenideElement loginButton = $("[type='submit']");

    public void openPage(){
        open("login");
    }

    public void login() {

        userInput.setValue("wapime5273@newtrea.com");
        passwordInput.setValue("TestTest123");
        loginButton.click();

    }

}
