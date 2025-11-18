package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ForgotPasswordTest extends BaseTest {
    String baseUrl = "https://opensource-demo.orangehrmlive.com/";

    @Before
    public void setup() {
        openBrowser(baseUrl);
    }

    @Test
    public void userShouldNavigateToForgotPasswordPageSuccessfully() {
        String expectedText = "Forgot your password?";
        WebElement loginBtn = driver.findElement(By.xpath("//p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']"));
        loginBtn.click();
        String expectedMText = "Reset Password";
        WebElement actualTextElement = driver.findElement(By.xpath("//h6"));
        WebElement loginBtn1 = driver.findElement(By.xpath("//button[@type='button']"));
        loginBtn1.click();
        String expectedEText = "Login";
        WebElement actualTextElement1 = driver.findElement(By.xpath("//h5"));
        Assert.assertEquals("not found", expectedEText, actualTextElement1.getText());

    }

    @After
    public void tearDown() {
        //closeBrowser


    }
}

