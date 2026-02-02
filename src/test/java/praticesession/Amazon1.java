package praticesession;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

public class Amazon1 {
    public static WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void openurl() {
        driver = new ChromeDriver();
        driver.get("https://www.google.com/");
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test(priority = 1)
    public void openamazon() {

        // Google search
        WebElement Gsearch = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@name='q']")));
        Gsearch.sendKeys("Amazon" + Keys.ENTER);

        // Click Amazon link
        WebElement Amazonsite = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//a[contains(@href,'https://www.amazon.in/')])[1]")));
        Amazonsite.click();

        // Amazon search
        WebElement searchbar = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
        searchbar.sendKeys("iphone 17 pro" + Keys.ENTER);

        // Scroll results
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");

        // Click first iPhone
        WebElement Iphone = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//img[@data-image-source-density='1'])[1]")));
        Iphone.click();

        // Switch to new product tab
        Set<String> windowIDs = driver.getWindowHandles();
        List<String> windowList = new ArrayList<>(windowIDs);
        driver.switchTo().window(windowList.get(1));

        // Scroll product page
        JavascriptExecutor js1 = (JavascriptExecutor) driver;
        js1.executeScript("window.scrollBy(0,500)");

        // Click Add to Cart
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("add-to-cart-button"))).click();
    }
}
