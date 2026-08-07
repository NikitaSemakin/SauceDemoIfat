package tests;

import io.qameta.allure.*;
import jdk.jfr.Description;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import user.User;
import user.UserFactory;
import static enums.TitleNaming.PRODUCTS;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static user.UserFactory.withAdminPermission;

@Epic("Интернет-магазин")
@Feature("Авторизация")
@Owner("Semakin Nikita stokaan@gmail.com")
public class LoginTest extends BaseTest {
    @Story("Корректная авторизация")
    @Test
    @Severity(SeverityLevel.BLOCKER)
    @TmsLink("SauceDemoIfat")
    @Issue("djsjsjj")
    @Description("Проверка корректной авторизации")
    public void correctLogin() {
        System.out.println("LoginTest.correctLogin running in thread: " + Thread.currentThread().getId());

        loginPage.open();
        loginPage.login(withAdminPermission());
        boolean titleDisplayed = productsPage.pageIsOpen();
        assertTrue(titleDisplayed);
        assertEquals(productsPage.getNamePage(), PRODUCTS.getDisplayName(),
                "Name of the page doesn't correspond to the expected");
    }

    @DataProvider()
    public Object[][] loginData() {
        return new Object[][]{
                {UserFactory.withIncorrectUsername(), "Epic sadface: Username and password do not match any user in this service"},
                {UserFactory.withIncorrectPassword(), "Epic sadface: Username and password do not match any user in this service"},
                {UserFactory.withLockedAdminPermission(), "Epic sadface: Sorry, this user has been locked out."},
                {UserFactory.withEmptyUsername(), "Epic sadface: Username is required"},
                {UserFactory.withEmptyPassword(), "Epic sadface: Password is required"},
                {UserFactory.withEmptyUsernameAndPassword(), "Epic sadface: Username is required"}
        };
    }

    @Story("Некорректная авторизация")
    @Test(priority = 2, dataProvider = "loginData")
    public void incorrectLogin(User user, String errorMsg) {
        System.out.println("LoginTest.incorrectLogin running in thread: " + Thread.currentThread().getId());
        loginPage.open();
        loginPage.login(user);
        assertTrue(loginPage.isErrorDisplayed());
        assertEquals(loginPage.getErrorText(), errorMsg);
    }
}
