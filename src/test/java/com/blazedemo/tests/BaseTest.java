package com.blazedemo.tests;

import com.blazedemo.utils.DriverFactory;
import com.blazedemo.utils.ScreenshotUtil;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;

public class BaseTest {

    protected WebDriver driver;
    protected static final String BASE_URL = "https://blazedemo.com";

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {

        driver = DriverFactory.getDriver();
        driver.get(BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {
            ScreenshotUtil.captureScreenshot(driver, result.getName());
        }

        DriverFactory.quitDriver();
    }
}
