package tests;

import goods.GoodsFactory;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import user.UserFactory;
import java.util.List;
import static checkoutdata.CheckoutDataFactory.validData;
import static enums.TitleNaming.*;
import static org.testng.Assert.assertEquals;

public class OverviewTest extends BaseTest {
    List<String> goodsList = GoodsFactory.getDefaultGoods();

    @Test
    public void overviewTest() {
        System.out.println("OverviewTest.overviewTest running in thread: " + Thread.currentThread().getId());
        SoftAssert softAssert = new SoftAssert();
        loginPage.open();
        loginPage.login(UserFactory.withAdminPermission());
        assertEquals(productsPage.getNamePage(), PRODUCTS.getDisplayName(),
                "Name of the page doesn't correspond to the expected");
        for (String goodName : goodsList) {
            productsPage.addToCart(goodName);
        }
        productsPage.switchToCart();
        softAssert.assertEquals(cartPage.getNamePage(), CART.getDisplayName(),
                "Name of the page doesn't correspond to the expected");
        softAssert.assertFalse(cartPage.getProductsNames().isEmpty());
        softAssert.assertEquals(cartPage.getProductsNames().size(), 3);
        softAssert.assertTrue(cartPage.getProductsNames().contains("Sauce Labs Fleece Jacket"));
        softAssert.assertEquals(cartPage.getProductsNames(), goodsList);
        cartPage.clickCheckout();
        softAssert.assertEquals(checkoutPage.getNamePage(), CHECKOUT.getDisplayName(),
                "Name of the page doesn't correspond to the expected");
        checkoutPage.checkout(validData());
        softAssert.assertEquals(overviewPage.getNamePage(), OVERVIEW.getDisplayName(),
                "Name of the page doesn't correspond to the expected");
        softAssert.assertEquals(
                overviewPage.getProductsNames(),
                goodsList,
                "Products in checkout don't correspond to added products");
        softAssert.assertEquals(
                overviewPage.getItemTotal(),
                overviewPage.getProductsTotal(),
                0.01,
                "Item total doesn't correspond to products prices"
        );
        overviewPage.clickFinish();
        softAssert.assertEquals(overviewPage.getNamePage(), FINISH.getDisplayName(),
                "Name of the page doesn't correspond to the expected");
        softAssert.assertAll();
    }
}
