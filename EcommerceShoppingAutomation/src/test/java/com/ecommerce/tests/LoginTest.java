package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLoginPageElements() {
        Assert.assertTrue(driver.findElement(By.id("user-name")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("password")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("login-button")).isDisplayed());
    }

    @Test
    public void verifyValidLogin() {
        loginAsStandardUser();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                "Valid login should open the products page.");
    }

    @Test
    public void verifyInvalidLogin() {
        driver.findElement(By.id("user-name")).sendKeys("wrong_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");
        driver.findElement(By.id("login-button")).click();

        String error = driver.findElement(By.cssSelector("[data-test='error']")).getText();
        Assert.assertTrue(error.toLowerCase().contains("username and password"),
                "An error message should be displayed for invalid login.");
    }
}
