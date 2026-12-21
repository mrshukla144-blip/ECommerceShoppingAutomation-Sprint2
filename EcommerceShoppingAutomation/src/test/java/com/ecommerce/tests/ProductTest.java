package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @Test
    public void verifyProductsPageOpens() {
        loginAsStandardUser();
        Assert.assertTrue(driver.findElement(By.className("inventory_list")).isDisplayed());
    }

    @Test
    public void verifyProductCardsAreDisplayed() {
        loginAsStandardUser();
        int productCount = driver.findElements(By.className("inventory_item")).size();
        System.out.println("Products displayed: " + productCount);
        Assert.assertTrue(productCount > 0, "No products are displayed.");
    }

    @Test
    public void verifyProductNamesAreDisplayed() {
        loginAsStandardUser();
        Assert.assertTrue(driver.findElements(By.className("inventory_item_name")).size() > 0);
    }
}
