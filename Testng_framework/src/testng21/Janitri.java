package testng21;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.*;

public class Janitri {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        // Setup ChromeDriver automatically
    	
        driver = new ChromeDriver();
        driver.get("https://dev-dash.janitri.in/");
        driver.manage().window().maximize();
    }

    @Test(priority = 1)
    public void testLoginButtonWhenFieldsAreEmpty() {
        WebElement loginBtn = driver.findElement(By.xpath("//button[normalize-space()='Log In']"));
        Assert.assertFalse(loginBtn.isEnabled(), "Login button should be disabled when fields are empty");
        loginBtn.click();
    }

    @Test(priority = 2)
    public void testInvalidLoginShowErrorMsg() {
        WebElement userIdField = driver.findElement(By.name("email"));
        WebElement passwordField = driver.findElement(By.name("//div[@class='login-form']//div[2]"));
        WebElement loginBtn = driver.findElement(By.xpath("//button[normalize-space()='Log In']"));

        userIdField.sendKeys("1234567");
        passwordField.sendKeys("456123");
        loginBtn.click();

        WebElement errorMsg = driver.findElement(By.xpath("//p[contains(text(),'Invalid')]")); 
        Assert.assertTrue(errorMsg.isDisplayed(), "Error message should be displayed for invalid login");
        System.out.println("Error message: " + errorMsg.getText());
    }

    @Test(priority = 3)
    public void testPasswordMaskedButton() {
        WebElement passwordField = driver.findElement(By.name("password"));
        WebElement eyeIcon = driver.findElement(By.xpath("//button[contains(@aria-label, 'toggle password visibility')]"));

        passwordField.clear();
        passwordField.sendKeys("testPassword");

        // Masked by default
        Assert.assertEquals(passwordField.getAttribute("type"), "password", "Password should be masked by default");

        // Unmask
        eyeIcon.click();
        Assert.assertEquals(passwordField.getAttribute("type"), "text", "Password should be visible after toggle");

        // Mask again
        eyeIcon.click();
        Assert.assertEquals(passwordField.getAttribute("type"), "password", "Password should be masked again");
    }

    @Test(priority = 4)
    public void validatePresenceOfPageElements() {
        Assert.assertTrue(driver.findElement(By.name("userId")).isDisplayed(), "User ID field is missing");
        Assert.assertTrue(driver.findElement(By.name("password")).isDisplayed(), "Password field is missing");
        Assert.assertTrue(driver.findElement(By.xpath("//button[contains(text(),'Log In')]")).isDisplayed(), "Login button is missing");
        Assert.assertTrue(driver.findElement(By.xpath("//button[contains(@aria-label, 'toggle password visibility')]")).isDisplayed(), "Eye icon is missing");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}