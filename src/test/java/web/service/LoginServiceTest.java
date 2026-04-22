package web.service;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginServiceTest {

    private WebDriver driver;

    @Before
    public void setUp() {

        // CHANGE path if needed
        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver.exe");

        driver = new ChromeDriver();

        // CHANGE path if needed
        driver.get("file:///D:/Down/java_projects/task7_1P/pages/login.html");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // ================================
    // ✅ SUCCESS TEST
    // ================================
    @Test
    public void testLoginSuccess() throws InterruptedException {

        driver.findElement(By.id("username")).sendKeys("palak");
        driver.findElement(By.id("passwd")).sendKeys("palak_pass");

        // BEST FIX
        ((JavascriptExecutor) driver).executeScript(
            "document.getElementById('dob').value='1990-01-01';"
        );

        driver.findElement(By.cssSelector("[type=submit]")).click();

        Thread.sleep(1000);

        String title = driver.getTitle();
        System.out.println("Title: " + title);

        Assert.assertEquals("success", title);
    }

    // ================================
    // ❌ WRONG PASSWORD
    // ================================
    @Test
    public void testLoginFail_WrongPassword() {

        driver.findElement(By.id("username")).sendKeys("palak");
        driver.findElement(By.id("passwd")).sendKeys("wrong");
        driver.findElement(By.id("dob")).sendKeys("1990-01-01");

        driver.findElement(By.cssSelector("[type=submit]")).click();

        String title = driver.getTitle();

        Assert.assertEquals("fail", title);
    }

    // ================================
    // ❌ WRONG USERNAME
    // ================================
    @Test
    public void testLoginFail_WrongUsername() {

        driver.findElement(By.id("username")).sendKeys("wrong");
        driver.findElement(By.id("passwd")).sendKeys("palak_pass");
        driver.findElement(By.id("dob")).sendKeys("1990-01-01");

        driver.findElement(By.cssSelector("[type=submit]")).click();

        String title = driver.getTitle();

        Assert.assertEquals("fail", title);
    }

    // ================================
    // ❌ WRONG DOB
    // ================================
    @Test
    public void testLoginFail_WrongDOB() {

        driver.findElement(By.id("username")).sendKeys("palak");
        driver.findElement(By.id("passwd")).sendKeys("palak_pass");
        driver.findElement(By.id("dob")).sendKeys("2000-01-01");

        driver.findElement(By.cssSelector("[type=submit]")).click();

        String title = driver.getTitle();

        Assert.assertEquals("fail", title);
    }

    // ================================
    // ❌ EMPTY FIELDS
    // ================================
    @Test
    public void testLoginFail_EmptyFields() {

        driver.findElement(By.id("username")).sendKeys("");
        driver.findElement(By.id("passwd")).sendKeys("");
        driver.findElement(By.id("dob")).sendKeys("");

        driver.findElement(By.cssSelector("[type=submit]")).click();

        String title = driver.getTitle();

        Assert.assertEquals("fail", title);
    }

    // ================================
    // ❌ INVALID DOB FORMAT
    // ================================
    @Test
    public void testLoginFail_InvalidDOB() {

        driver.findElement(By.id("username")).sendKeys("palak");
        driver.findElement(By.id("passwd")).sendKeys("palak_pass");
        WebElement dob = driver.findElement(By.id("dob"));
        dob.clear();
        dob.sendKeys("2000-01-01");

        driver.findElement(By.cssSelector("[type=submit]")).click();

        String title = driver.getTitle();

        Assert.assertEquals("fail", title);
    }

    // ================================
    // ❌ SHORT USERNAME
    // ================================
    @Test
    public void testLoginFail_ShortUsername() {

        driver.findElement(By.id("username")).sendKeys("pa");
        driver.findElement(By.id("passwd")).sendKeys("palak_pass");
        driver.findElement(By.id("dob")).sendKeys("1990-01-01");

        driver.findElement(By.cssSelector("[type=submit]")).click();

        String title = driver.getTitle();

        Assert.assertEquals("fail", title);
    }

    // ================================
    // ❌ SHORT PASSWORD
    // ================================
    @Test
    public void testLoginFail_ShortPassword() {

        driver.findElement(By.id("username")).sendKeys("palak");
        driver.findElement(By.id("passwd")).sendKeys("123");
        driver.findElement(By.id("dob")).sendKeys("1990-01-01");

        driver.findElement(By.cssSelector("[type=submit]")).click();

        String title = driver.getTitle();

        Assert.assertEquals("fail", title);
    }

}