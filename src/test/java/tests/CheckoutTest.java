package tests;

import goods.GoodsFactory;
import org.testng.annotations.Test;
import user.UserFactory;
import java.util.List;
import static checkoutdata.CheckoutDataFactory.validData;
import static enums.TitleNaming.*;
import static org.testng.Assert.*;

public class CheckoutTest extends BaseTest {
    List<String> goodsList = GoodsFactory.getDefaultGoods();
    @Test
    public void checkoutTest() {
        System.out.println("CheckoutTest.checkoutTest running in thread: " + Thread.currentThread().getId());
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
        checkoutPage.checkout(validData());
        assertEquals(overviewPage.getNamePage(), OVERVIEW.getDisplayName(),
                "Name of the page doesn't correspond to the expected");
    }
}
