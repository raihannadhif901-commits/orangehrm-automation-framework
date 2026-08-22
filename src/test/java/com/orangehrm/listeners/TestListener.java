package com.orangehrm.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.orangehrm.driver.DriverFactory;
import com.orangehrm.utils.ExtentReportManager;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(TestListener.class);
    private static final ExtentReports extent = ExtentReportManager.getInstance();
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        log.info("========== Memulai Test: {} ==========", result.getMethod().getMethodName());
        ExtentTest test = extent.createTest(result.getMethod().getMethodName(), result.getMethod().getDescription());
        testThread.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info(">>> Test PASSED: {}", result.getMethod().getMethodName());
        testThread.get().log(Status.PASS, "Test Berhasil (PASSED)");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.error("XXX Test FAILED: {}", testName);
        log.error("Penyebab error: ", result.getThrowable());

        testThread.get().log(Status.FAIL, "Test Gagal: " + result.getThrowable().getMessage());

        // Ambil screenshot otomatis
        String screenshotPath = takeScreenshot(testName);
        if (screenshotPath != null) {
            testThread.get().addScreenCaptureFromPath(screenshotPath, "Screenshot Bukti Failure");
            log.info("Screenshot failure disimpan di: {}", screenshotPath);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("--- Test SKIPPED: {}", result.getMethod().getMethodName());
        testThread.get().log(Status.SKIP, "Test dilewati (SKIPPED)");
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("Semua test selesai dieksekusi. Menyusun ExtentReport...");
        if (extent != null) {
            extent.flush();
        }
    }

    private String takeScreenshot(String testName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) DriverFactory.getDriver();
            File srcFile = ts.getScreenshotAs(OutputType.FILE);

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String destPath = System.getProperty("user.dir") + "/test-output/screenshots/" + testName + "_" + timestamp + ".png";

            File destFile = new File(destPath);
            FileUtils.copyFile(srcFile, destFile);
            return destPath;
        } catch (IOException e) {
            log.error("Gagal mengambil screenshot: {}", e.getMessage());
            return null;
        }
    }
}