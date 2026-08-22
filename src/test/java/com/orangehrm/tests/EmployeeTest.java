package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EmployeeTest extends BaseTest {

    @Test(priority = 1, description = "Verifikasi pencarian employee di menu PIM")
    public void testSearchEmployee() {
        log.info("Melakukan login terlebih dahulu");
        driver.findElement(By.name("username")).sendKeys(ConfigReader.getProperty("username"));
        driver.findElement(By.name("password")).sendKeys(ConfigReader.getProperty("password"));
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        log.info("Membuka menu PIM (Employee Management)");
        driver.findElement(By.xpath("//span[text()='PIM']")).click();

        log.info("Melakukan klik tombol Search untuk memuat daftar employee");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement tableResult = driver.findElement(By.cssSelector(".oxd-table-body"));
        Assert.assertTrue(tableResult.isDisplayed(), "Tabel daftar employee tidak ditemukan!");
        log.info("Daftar employee berhasil ditampilkan");
    }
}