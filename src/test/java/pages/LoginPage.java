package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import user.User;

public class LoginPage extends BasePage {
    private final By loginInput = By.xpath("//input[@id='user-name']");
    private final By passwordInput = By.cssSelector("#password");
    private final By loginButton = By.cssSelector("#login-button");
    private final By error = By.xpath(DATA_TEST.formatted("error"));

    public LoginPage(WebDriver driver) {
       super(driver);
    }

    @Step("Открытие браузера")
    public void open() {
        driver.get(BASE_URL);
    }

    @Step("Логинимся кредами: {user.login}, пароль: {user.password}")
    public void login(User user) {
        driver.findElement(loginInput).sendKeys(user.getLogin());
        driver.findElement(passwordInput).sendKeys(user.getPassword());
        driver.findElement(loginButton).click();
    }

    @Step("Проверяем отображается ли сообщение об ошибке")
    public boolean isErrorDisplayed() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(error));
        return driver.findElement(error).isDisplayed();
    }

    @Step("Проверяем текст сообщения об ошибке")
    public String getErrorText() {
        return driver.findElement(error).getText();
    }
}
