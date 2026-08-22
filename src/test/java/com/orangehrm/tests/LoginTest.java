package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Verifikasi login berhasil dengan kredensial valid")
    public void testValidLogin() {
        log.info("Menginput username valid");
        driver.findElement(By.name("username")).sendKeys(ConfigReader.getProperty("username"));

        log.info("Menginput password");
        driver.findElement(By.name("password")).sendKeys(ConfigReader.getProperty("password"));

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement dashboardHeader = driver.findElement(By.cssSelector(".oxd-topbar-header-breadcrumb h6"));
        Assert.assertTrue(dashboardHeader.isDisplayed(), "Dashboard header tidak muncul!");
        Assert.assertEquals(dashboardHeader.getText(), "Dashboard", "Teks Dashboard tidak sesuai!");
        log.info("Valid login berhasil terverifikasi");
    }

    @Test(priority = 2, description = "Verifikasi pesan error muncul saat login gagal")
    public void testInvalidLogin() {
        log.info("Menginput username yang salah");
        driver.findElement(By.name("username")).sendKeys("UserSalah");

        log.info("Menginput password yang salah");
        driver.findElement(By.name("password")).sendKeys("PasswordSalah");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement errorAlert = driver.findElement(By.cssSelector(".oxd-alert-content-text"));
        Assert.assertTrue(errorAlert.isDisplayed(), "Alert error tidak tampil!");
        Assert.assertEquals(errorAlert.getText(), "Invalid credentials", "Pesan error tidak sesuai!");
        log.info("Invalid login berhasil divalidasi dengan pesan error: Invalid credentials");
    }
}