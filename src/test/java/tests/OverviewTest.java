package tests;

import goods.GoodsFactory;
import org.testng.annotations.Test;
import user.UserFactory;
import java.util.List;
import static checkoutdata.CheckoutDataFactory.validData;
import static enums.TitleNaming.*;
import static org.testng.Assert.*;
import static org.testng.Assert.assertEquals;

public class OverviewTest extends BaseTest {
    List<String> goodsList = GoodsFactory.getDefaultGoods();

    @Test
    public void overviewTest() {
        System.out.println("OverviewTest.overviewTest running in thread: " + Thread.currentThread().getId());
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
        assertEquals(
                overviewPage.getProductsNames(),
                goodsList,
                "Products in checkout don't correspond to added products");
        assertEquals(
                overviewPage.getItemTotal(),
                overviewPage.getProductsTotal(),
                0.01,
                "Item total doesn't correspond to products prices"
        );
        overviewPage.clickFinish();
        assertEquals(overviewPage.getNamePage(), FINISH.getDisplayName(),
                "Name of the page doesn't correspond to the expected");
    }
}
