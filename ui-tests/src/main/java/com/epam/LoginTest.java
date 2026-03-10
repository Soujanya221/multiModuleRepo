package com.epam;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class LoginTest {
    @Test
    public void testLogin() {

        WebDriver driver = DriverFactory.createDriver("chrome");

        driver.get("https://example.com");

        driver.quit();
    }
}
