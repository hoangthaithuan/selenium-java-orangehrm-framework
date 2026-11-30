package orange.users;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Level02_BasePage_III_Extend extends BasePage {

    private WebDriver driver;
    private String pageUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    @BeforeClass
    public void beforeClass() {
        driver = new FirefoxDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
    }

    @Test
    public void Login_01_Empty() {
        openPageURL(driver, pageUrl);

        sendKeyToElement(driver, "input[name='username']", "");
        sendKeyToElement(driver, "input[name='password']", "");

        clickToElement(driver, "button.orangehrm-login-button");
        
        Assert.assertEquals(getElementText(driver, "//input[@name='username']/parent::div/following-sibling::span"), "Required");
        Assert.assertEquals(getElementText(driver, "//input[@name='password']/parent::div/following-sibling::span"), "Required");

    }

    @Test
    public void Login_02_Invalid_Username() {
        openPageURL(driver, pageUrl);

        sendKeyToElement(driver, "input[name='username']", "thuan@gmail.com");
        sendKeyToElement(driver, "input[name='password']", "admin123");
        clickToElement(driver, "button.orangehrm-login-button");

        Assert.assertEquals(getElementText(driver,"div.orangehrm-login-error p.oxd-alert-content-text"), "Invalid credentials");
    }

    @Test
    public void Login_03_Invalid_Password() {
        openPageURL(driver, pageUrl);

        sendKeyToElement(driver, "input[name='username']", "Admin");
        sendKeyToElement(driver, "input[name='password']", "bomaylaai");
        clickToElement(driver, "button.orangehrm-login-button");

        Assert.assertEquals(getElementText(driver,"div.orangehrm-login-error p.oxd-alert-content-text"), "Invalid credentials");
    }

    //@Test
    public void Login_04_Valid_Username_Password() {
        openPageURL(driver, pageUrl);

        sendKeyToElement(driver, "input[name='username']","Admin");
        sendKeyToElement(driver, "input[name='password']","admin123");
        clickToElement(driver, "button.orangehrm-login-button");

        Assert.assertTrue(isAllLoadingSpinnerInvisible());

        Assert.assertEquals(getElementText(driver,"div.oxd-topbar-header-title h6"), "Dashboard");
    }

    private boolean isAllLoadingSpinnerInvisible() {
        return new WebDriverWait(driver, Duration.ofSeconds(30)).until(ExpectedConditions.invisibilityOfAllElements(driver.findElement(By.cssSelector(""))));
    }

    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}
