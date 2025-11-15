package Sanju.FrameWorkds;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAlonST {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		driver.get("https://rahulshettyacademy.com/client");
		driver.manage().window().maximize();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));
		wait.until(ExpectedConditions.not(ExpectedConditions.titleIs("")));

		driver.findElement(By.id("userEmail")).sendKeys("sanju1@mail.com");
		driver.findElement(By.id("userPassword")).sendKeys("San@123");
		driver.findElement(By.id("login")).click();
		Thread.sleep(2000);
	WebElement	error=driver.findElement(By.cssSelector("[class=\"ng-tns-c4-12 toast-message ng-star-inserted\"]"));
	Assert.assertEquals("Incorrect email or password.", error);
		List<WebElement> products = driver.findElements(By.cssSelector("div[class*='col-lg-4']"));

		String proList = "ADIDAS ORIGINAL";

		for (WebElement e : products) {
			if (e.getText().contains(proList)) {
				driver.findElement(By.xpath("//button[@class=\"btn w-10 rounded\"]")).click();
			}
		}
		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.xpath("//div[@class=\"toast-bottom-right toast-container\"]")));
		driver.findElement(By.cssSelector("button[routerlink*=\"cart\"]")).click();

		List<WebElement> cartList = driver.findElements(By.xpath("//h1[text()='My Cart']//following::h3"));

		for (WebElement e1 : cartList) {
			if (e1.getText().contains(proList)) {
				Assert.assertTrue(true);
			}
		}

		driver.findElement(By.xpath("//span[text()='Total']//following::button")).click();

		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//input[@placeholder=\"Select Country\"]"))).click()
				.sendKeys("India").build().perform();

		action.moveToElement(driver.findElement(By.xpath("(//span[@class=\"ng-star-inserted\"])[2]"))).click().build()
				.perform();

		driver.findElement(By.cssSelector("a.action__submit ")).click();

		String actualPlaceMessage = driver.findElement(By.cssSelector("h1[class=\"hero-primary\"]")).getText();

		String expectedPlaceMessage = "Thankyou for the order.";

		Assert.assertEquals(actualPlaceMessage, expectedPlaceMessage.toUpperCase());
		
		
		driver.quit();
		
		
		

	}

}
