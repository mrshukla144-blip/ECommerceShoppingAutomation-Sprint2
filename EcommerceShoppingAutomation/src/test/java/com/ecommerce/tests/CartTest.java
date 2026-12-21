package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void verifyAddProductToCart() {
        loginAsStandardUser();
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(cartCount, "1", "Cart should contain one item.");
    }

    @Test
    public void verifyRemoveProductFromCart() {
        loginAsStandardUser();
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("remove-sauce-labs-backpack")).click();

        Assert.assertEquals(driver.findElements(By.className("shopping_cart_badge")).size(), 0,
                "Cart badge should disappear after removing the only item.");
    }

    @Test
    public void verifyCartPageOpens() {
        loginAsStandardUser();
        driver.findElement(By.className("shopping_cart_link")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"));
    }
}
