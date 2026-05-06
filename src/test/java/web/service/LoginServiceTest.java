package web.service;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginServiceTest {

    private WebDriver driver;

    @Before
    public void setUp() {

        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver.exe");

        driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));

        driver.get("file:///D:/Down/java_projects/task7_1P/pages/login.html");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // =========================
    // ✅ SUCCESS
    // =========================
    @Test
    public void testLoginSuccess() throws InterruptedException {

        driver.findElement(By.id("username")).sendKeys("palak");
        driver.findElement(By.id("passwd")).sendKeys("palak_pass");

        ((JavascriptExecutor) driver).executeScript(
            "document.getElementById('dob').value='1990-01-01';"
        );

        driver.findElement(By.id("loginBtn")).click();

        Thread.sleep(1000);

        Assert.assertEquals("success", driver.getTitle());
    }

    // =========================
    // ❌ WRONG PASSWORD
    // =========================
    @Test
    public void testLoginFail_WrongPassword() throws InterruptedException {

        driver.findElement(By.id("username")).sendKeys("palak");
        driver.findElement(By.id("passwd")).sendKeys("wrong");
        driver.findElement(By.id("dob")).sendKeys("1990-01-01");

        driver.findElement(By.id("loginBtn")).click();

        Thread.sleep(1000);

        Assert.assertEquals("fail", driver.getTitle());
    }

    // =========================
    // ❌ WRONG USERNAME
    // =========================
    @Test
    public void testLoginFail_WrongUsername() throws InterruptedException {

        driver.findElement(By.id("username")).sendKeys("wrong");
        driver.findElement(By.id("passwd")).sendKeys("palak_pass");
        driver.findElement(By.id("dob")).sendKeys("1990-01-01");

        driver.findElement(By.id("loginBtn")).click();

        Thread.sleep(1000);

        Assert.assertEquals("fail", driver.getTitle());
    }

    // =========================
    // ❌ WRONG DOB
    // =========================
    @Test
    public void testLoginFail_WrongDOB() throws InterruptedException {

        driver.findElement(By.id("username")).sendKeys("palak");
        driver.findElement(By.id("passwd")).sendKeys("palak_pass");
        driver.findElement(By.id("dob")).sendKeys("2000-01-01");

        driver.findElement(By.id("loginBtn")).click();

        Thread.sleep(1000);

        Assert.assertEquals("fail", driver.getTitle());
    }
    // =========================
    // ❌ EMPTY FIELDS
    // =========================
    @Test
    public void testLoginFail_EmptyFields() throws InterruptedException {

        driver.findElement(By.id("loginBtn")).click();

        Thread.sleep(1000);

        Assert.assertEquals("fail", driver.getTitle());
    }
    // =========================
    // ❌ INVALID DOB FORMAT (FIXED)
    // =========================
    @Test
    public void testLoginFail_InvalidDOB() throws InterruptedException {

        driver.findElement(By.id("username")).sendKeys("palak");
        driver.findElement(By.id("passwd")).sendKeys("palak_pass");

        ((JavascriptExecutor) driver).executeScript(
            "document.getElementById('dob').value='01-01-1990';"
        );

        driver.findElement(By.id("loginBtn")).click();

        Thread.sleep(1000);

        Assert.assertEquals("fail", driver.getTitle());
    }
    // =========================
    // ❌ SHORT USERNAME
    // =========================
    @Test
    public void testLoginFail_ShortUsername() throws InterruptedException {

        driver.findElement(By.id("username")).sendKeys("pa");
        driver.findElement(By.id("passwd")).sendKeys("palak_pass");
        driver.findElement(By.id("dob")).sendKeys("1990-01-01");

        driver.findElement(By.id("loginBtn")).click();

        Thread.sleep(1000);

        Assert.assertEquals("fail", driver.getTitle());
    }
    // =========================
    // ❌ SHORT PASSWORD
    // =========================
    @Test
    public void testLoginFail_ShortPassword() throws InterruptedException {

        driver.findElement(By.id("username")).sendKeys("palak");
        driver.findElement(By.id("passwd")).sendKeys("123");
        driver.findElement(By.id("dob")).sendKeys("1990-01-01");

        driver.findElement(By.id("loginBtn")).click();

        Thread.sleep(1000);

        Assert.assertEquals("fail", driver.getTitle());
    }
}