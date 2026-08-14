package tests;

import goods.GoodsFactory;
import io.qameta.allure.Step;
import org.testng.annotations.Test;
import user.UserFactory;
import java.util.List;
import static enums.TitleNaming.*;
import static org.testng.Assert.*;
import static org.testng.Assert.assertEquals;

public class CartTest extends BaseTest {
    List<String> goodsList = GoodsFactory.getDefaultGoods();

    @Step("Проверяем добавления товаров в корзину")
    @Test
    public void checkGoodsAdded() {
        System.out.println("CartTest.checkGoodsAdded running in thread: " + Thread.currentThread().getId());
        loginPage.open();
        loginPage.login(UserFactory.withAdminPermission());
        assertEquals(productsPage.getNamePage(), PRODUCTS.getDisplayName(),
                "Name of the page doesn't correspond to the expected");
        for (String goodName : goodsList) {
            productsPage.addToCart(goodName);
        }
        productsPage.switchToCart();
        assertEquals(productsPage.getNamePage(), CART.getDisplayName(),
                "Name of the page doesn't correspond to the expected");
        assertFalse(cartPage.getProductsNames().isEmpty());
        assertEquals(cartPage.getProductsNames().size(), 3);
        assertTrue(cartPage.getProductsNames().contains("Sauce Labs Fleece Jacket"));
        assertEquals(cartPage.getProductsNames(), goodsList);
        cartPage.clickCheckout();
        assertEquals(checkoutPage.getNamePage(), CHECKOUT.getDisplayName(),
                "Name of the page doesn't correspond to the expected");
    }
}
