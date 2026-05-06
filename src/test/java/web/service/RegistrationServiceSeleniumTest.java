package web.service;

import org.junit.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistrationServiceSeleniumTest {

    private WebDriver driver;

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver\\chromedriver.exe");

        driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));
        driver.get("file:///D:/Down/java_projects/task7_1P/pages/register.html");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    // =========================
    // ✅ SUCCESS TEST
    // =========================
    @Test
    public void testRegistrationSuccess() throws InterruptedException {

        driver.findElement(By.id("fname")).sendKeys("Palak");
        driver.findElement(By.id("lname")).sendKeys("Sharma");
        driver.findElement(By.id("email")).sendKeys("palak@gmail.com");

        ((JavascriptExecutor) driver).executeScript(
            "document.getElementById('dob').value='1990-01-01';"
        );

        driver.findElement(By.id("submitBtn")).click();

        Thread.sleep(1000);

        String title = driver.getTitle();
        System.out.println("Title: " + title);

        Assert.assertEquals("success", title);
    }

    // =========================
    // ❌ EMPTY FIELDS TEST
    // =========================
    @Test
    public void testRegistrationFail_Empty() throws InterruptedException {

        driver.findElement(By.id("submitBtn")).click();

        Thread.sleep(1000);

        String title = driver.getTitle();
        System.out.println("Title: " + title);

        Assert.assertEquals("fail", title);
    }

    // =========================
    // ❌ INVALID EMAIL
    // =========================
    @Test
    public void testRegistrationFail_InvalidEmail() throws InterruptedException {

        driver.findElement(By.id("fname")).sendKeys("Palak");
        driver.findElement(By.id("lname")).sendKeys("Sharma");
        driver.findElement(By.id("email")).sendKeys("palakgmail.com");

        ((JavascriptExecutor) driver).executeScript(
            "document.getElementById('dob').value='1990-01-01';"
        );

        driver.findElement(By.id("submitBtn")).click();

        Thread.sleep(1000);

        String title = driver.getTitle();

        Assert.assertEquals("fail", title);
    }
}