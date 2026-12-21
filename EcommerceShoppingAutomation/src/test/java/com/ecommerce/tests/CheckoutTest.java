package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void verifyCheckoutInformationFields() {
        loginAsStandardUser();
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();

        Assert.assertTrue(driver.findElement(By.id("first-name")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("last-name")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("postal-code")).isDisplayed());
    }

    @Test
    public void verifyCompleteCheckoutFlow() {
        loginAsStandardUser();
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();

        driver.findElement(By.id("first-name")).sendKeys("Test");
        driver.findElement(By.id("last-name")).sendKeys("Customer");
        driver.findElement(By.id("postal-code")).sendKeys("400001");
        driver.findElement(By.id("continue")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two.html"));
        driver.findElement(By.id("finish")).click();

        String confirmation = driver.findElement(By.className("complete-header")).getText();
        Assert.assertTrue(confirmation.toLowerCase().contains("thank you"));
    }
}
