package pages;

import checkoutdata.CheckoutData;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    private final By firstNameInput = By.xpath(DATA_TEST.formatted("firstName"));
    private final By lastNameInput = By.xpath(DATA_TEST.formatted("lastName"));
    private final By postalCodeInput = By.xpath(DATA_TEST.formatted("postalCode"));
    private final By continueBtn = By.xpath(DATA_TEST.formatted("continue"));

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    @Step("Вводим данные для оформления заказа")
    public void checkout (CheckoutData checkoutData) {
        driver.findElement(firstNameInput).sendKeys(checkoutData.getFirstName());
        driver.findElement(lastNameInput).sendKeys(checkoutData.getLastName());
        driver.findElement(postalCodeInput).sendKeys(checkoutData.getPostalCode());
        driver.findElement(continueBtn).click();
    }
}
