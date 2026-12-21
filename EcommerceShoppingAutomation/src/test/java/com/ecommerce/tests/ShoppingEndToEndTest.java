package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ShoppingEndToEndTest extends BaseTest {

    @Test
    public void completeShoppingJourney() {
        // 1. Login
        loginAsStandardUser();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));

        // 2. Add a product
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        // 3. Open cart and verify item
        driver.findElement(By.className("shopping_cart_link")).click();
        Assert.assertEquals(driver.findElements(By.className("cart_item")).size(), 1);

        // 4. Checkout
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys("Test");
        driver.findElement(By.id("last-name")).sendKeys("Customer");
        driver.findElement(By.id("postal-code")).sendKeys("400001");
        driver.findElement(By.id("continue")).click();

        // 5. Finish order and verify confirmation
        driver.findElement(By.id("finish")).click();
        Assert.assertTrue(driver.findElement(By.className("complete-header"))
                .getText().toLowerCase().contains("thank you"));
    }
}
